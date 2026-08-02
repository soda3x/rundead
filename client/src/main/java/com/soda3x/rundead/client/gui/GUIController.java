package com.soda3x.rundead.client.gui;

import org.kordamp.ikonli.javafx.FontIcon;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.shape.Circle;

public class GUIController {

  private static final Logger LOGGER = LoggerFactory.getLogger(GUIController.class);

  @FXML
  private Circle m_appStatus;

  @FXML
  private Label m_appStatusLabel;

  @FXML
  private TextField m_commandField;

  @FXML
  private TextArea m_consoleField;

  @FXML
  private Label m_cpuUsageLabel;

  @FXML
  private Label m_currentPlayersLabel;

  @FXML
  private Button m_qaBroadcastMsgBtn;

  @FXML
  private Button m_qaForceSaveBtn;

  @FXML
  private Button m_qaRestartServerBtn;

  @FXML
  private Label m_ramUsageLabel;

  @FXML
  private Button m_sendBtn;

  @FXML
  private Label m_statusLabel;

  @FXML
  private Button m_themeToggleBtn;

  @FXML
  private FontIcon m_themeToggleIcon;

  @FXML
  private Label m_uptimeLabel;

  @FXML
  void onThemeSwitchPressed(ActionEvent event) {
    if (GUIManager.INSTANCE.isDarkMode()) {
      m_themeToggleIcon.setIconLiteral("mdi2w-weather-sunny");
      GUIManager.INSTANCE.setLightMode();
    } else {
      m_themeToggleIcon.setIconLiteral("mdi2w-weather-night");
      GUIManager.INSTANCE.setDarkMode();
    }
  }

  @FXML
  void OnQaForceSavePressed(ActionEvent event) {
    LOGGER.debug("Force Save Pressed");
  }

  @FXML
  void onMenuBarAboutPressed(ActionEvent event) {
    LOGGER.debug("About Pressed");
  }

  @FXML
  void onMenuBarClosePressed(ActionEvent event) {
    LOGGER.debug("Close Pressed");
  }

  @FXML
  void onQaBroadcastPressed(ActionEvent event) {
    LOGGER.debug("Broadcast Message Pressed");
  }

  @FXML
  void onQaRestartPressed(ActionEvent event) {
    LOGGER.debug("Restart Server pressed");
  }

  @FXML
  void onSendPressed(ActionEvent event) {
    LOGGER.debug("Send Pressed");
  }

}
