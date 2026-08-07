package com.soda3x.rundead.client.gui;

import java.io.IOException;
import java.net.URL;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import atlantafx.base.theme.PrimerDark;
import atlantafx.base.theme.PrimerLight;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public enum GUIManager {

  INSTANCE;

  private final Logger LOGGER = LoggerFactory.getLogger(GUIManager.class);

  private final int DEFAULT_WIDTH = 1280;
  private final int DEFAULT_HEIGHT = 720;

  private GUIController m_guiController;
  private boolean m_isDarkMode;

  public void setLightMode() {
    LOGGER.debug("Setting theme to Light Mode");
    m_isDarkMode = false;
    Application.setUserAgentStylesheet(new PrimerLight().getUserAgentStylesheet());
  }

  public void setDarkMode() {
    LOGGER.debug("Setting theme to Dark Mode");
    m_isDarkMode = true;
    Application.setUserAgentStylesheet(new PrimerDark().getUserAgentStylesheet());
  }

  public boolean isDarkMode() {
    return m_isDarkMode;
  }

  public void init(Stage stage) throws IOException {
    stage.getIcons().add(new Image(getClass().getResourceAsStream("/images/icon.png")));
    stage.setTitle("RUNDEAD - Project Zomboid Server Manager");
    URL fxmlUrl = getClass().getResource("/fxml/rundead.fxml");

    // Load the view hierarchy
    Parent root = FXMLLoader.load(fxmlUrl);
    stage.setScene(new Scene(root, DEFAULT_WIDTH, DEFAULT_HEIGHT));
    stage.show();
  }

  public void setController(GUIController ctrlr) {
    m_guiController = ctrlr;
  }

  public void appendLog(String text) {
    Platform.runLater(() -> {
      m_guiController.getConsole().appendText(text + "\n");
      m_guiController.getConsole().setScrollTop(Double.MAX_VALUE);
    });
  }

}
