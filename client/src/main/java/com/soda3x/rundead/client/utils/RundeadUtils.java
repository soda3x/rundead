package com.soda3x.rundead.client.utils;

import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class RundeadUtils {

  private RundeadUtils() {
    // utility class
  }

  public static Path getAppDirectory(Class<?> contextClass) {
    try {
      Path path = Paths.get(contextClass.getProtectionDomain().getCodeSource().getLocation().toURI());

      if (path.toString().endsWith(".jar")) {
        return path.getParent();
      }
      return path;
    } catch (URISyntaxException e) {
      throw new RuntimeException("Unable to resolve application directory", e);
    }
  }

}
