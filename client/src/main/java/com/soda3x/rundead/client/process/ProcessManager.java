package com.soda3x.rundead.client.process;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.soda3x.rundead.client.gui.GUIManager;

public enum ProcessManager {

  INSTANCE;

  private static final Logger LOGGER = LoggerFactory.getLogger(ProcessManager.class);

  private static final String STEAM_CMD_URL = "https://steamcdn-a.akamaihd.net/client/installer/steamcmd.zip";

  private List<ChangeListener> m_listeners;

  private ProcessManager() {
    m_listeners = new ArrayList<>();
  }

  public void addListener(ChangeListener listener) {
    m_listeners.add(listener);
  }

  public void removeListener(ChangeListener listener) {
    m_listeners.remove(listener);
  }

  private void notifyListeners(String message) {
    m_listeners.forEach(l -> l.stateChanged(new ChangeEvent(message)));
  }

  public boolean isSteamCmdInstalled(String destinationPath) {
    Path targetDir = Paths.get(destinationPath);
    if (!Files.exists(targetDir) || !Files.isDirectory(targetDir)) {
      return false;
    }

    // Check for Windows executable or Linux/macOS script
    Path windowsExecutable = targetDir.resolve("steamcmd.exe");
    Path unixScript = targetDir.resolve("steamcmd.sh");

    return Files.exists(windowsExecutable) || Files.exists(unixScript);
  }

  public void setupSteamCmd(String destinationPath) {
    try {
      Path targetDir = Paths.get(destinationPath);
      if (!Files.exists(targetDir)) {
        Files.createDirectories(targetDir);
      }

      Path zipFilePath = targetDir.resolve("steamcmd.zip");

      // Download SteamCMD zip archive
      LOGGER.info("Downloading SteamCMD...");
      HttpClient client = HttpClient.newBuilder()
          .followRedirects(HttpClient.Redirect.NORMAL)
          .build();

      HttpRequest request = HttpRequest.newBuilder()
          .uri(URI.create(STEAM_CMD_URL))
          .build();

      HttpResponse<Path> response = client.send(request, HttpResponse.BodyHandlers.ofFile(zipFilePath));

      if (response.statusCode() != 200) {
        LOGGER.error("Failed to download. HTTP Status: {}", response.statusCode());
        return;
      }

      // Extract contents to the target directory
      LOGGER.info("Extracting archive...");
      try (ZipInputStream zis = new ZipInputStream(Files.newInputStream(zipFilePath))) {
        ZipEntry entry = zis.getNextEntry();
        while (entry != null) {
          Path newFilePath = targetDir.resolve(entry.getName());
          if (entry.isDirectory()) {
            Files.createDirectories(newFilePath);
          } else {
            Files.createDirectories(newFilePath.getParent());
            try (FileOutputStream fos = new FileOutputStream(newFilePath.toFile())) {
              byte[] buffer = new byte[8192];
              int len;
              while ((len = zis.read(buffer)) > 0) {
                fos.write(buffer, 0, len);
              }
            }
          }
          zis.closeEntry();
          entry = zis.getNextEntry();
        }
      }

      // Remove the zip file after successful extraction
      Files.deleteIfExists(zipFilePath);
      LOGGER.info("SteamCMD successfully installed at: {}", targetDir.toAbsolutePath());

    } catch (IOException | InterruptedException e) {
      LOGGER.error("An error occurred during SteamCMD setup: {}", e.getMessage());
      Thread.currentThread().interrupt();
    }
  }

  public void installUpdatePZServer(String steamCmdPath, String serverInstallPath) {
    Path steamCmdFile = Paths.get(steamCmdPath);
    if (!Files.exists(steamCmdFile)) {
      GUIManager.INSTANCE.appendLog("Error: SteamCMD executable not found at: " + steamCmdFile.toAbsolutePath());
      return;
    }

    Path absoluteInstallPath = Paths.get(serverInstallPath).toAbsolutePath();

    new Thread(() -> {
      try {
        GUIManager.INSTANCE.appendLog("Downloading / updating Project Zomboid Dedicated Server...\n");
        GUIManager.INSTANCE.appendLog("Sometimes it may look like it isn't doing anything, just be patient :) ...\n");

        ProcessBuilder processBuilder = new ProcessBuilder(
            steamCmdFile.toAbsolutePath().toString(),
            "+login", "anonymous",
            "+force_install_dir", absoluteInstallPath.toString(),
            "+app_update", "380870", "validate",
            "+quit");

        processBuilder.redirectErrorStream(true);
        Process process = processBuilder.start();

        // Read output line-by-line in real-time
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
          String line;
          while ((line = reader.readLine()) != null) {
            final String currentLine = line;
            // Safely update the JavaFX UI element on the JavaFX Application Thread
            GUIManager.INSTANCE.appendLog(currentLine);
          }
        }

        int exitCode = process.waitFor();
        if (exitCode == 0) {
          GUIManager.INSTANCE.appendLog("Project Zomboid Dedicated Server successfully installed/updated!");
          notifyListeners("installUpdatePZServer;success");
        } else {
          GUIManager.INSTANCE.appendLog("SteamCMD exited with non-zero error code: " + exitCode);
          notifyListeners("installUpdatePZServer;error");
        }

      } catch (IOException | InterruptedException e) {
        GUIManager.INSTANCE.appendLog("An error occurred: " + e.getMessage());
        notifyListeners("installUpdatePZServer;error");
        Thread.currentThread().interrupt();
      }
    }).start();
  }

}
