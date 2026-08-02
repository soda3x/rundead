package com.soda3x.rundead.client;

import com.soda3x.rundead.client.gui.GUIManager;

import javafx.application.Application;
import javafx.stage.Stage;

public class RundeadClient extends Application {

  public static void main(String[] args) {
    launch(args);
  }

  @Override
  public void start(Stage stage) throws Exception {
    GUIManager.INSTANCE.setDarkMode();
    GUIManager.INSTANCE.init(stage);
  }

}
