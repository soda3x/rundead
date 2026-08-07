package com.soda3x.rundead.client.gui;

import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import org.kordamp.ikonli.javafx.FontIcon;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.soda3x.rundead.client.process.ProcessManager;
import com.soda3x.rundead.client.server.ServerController;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class GUIController implements ChangeListener {

  private static final Logger LOGGER = LoggerFactory.getLogger(GUIController.class);

  private boolean m_serverRunning;
  private ServerController m_serverCtrlr;

  @FXML
  private CheckBox m_autoRestart;

  @FXML
  private TextField m_autoRestartField;

  @FXML
  private TextField m_commandField;

  @FXML
  private TextArea m_consoleField;

  @FXML
  private Label m_cpuUsageLabel;

  @FXML
  private Label m_currentPlayersLabel;

  @FXML
  private Button m_loadBtn;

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
  private TextField m_serverPath;

  @FXML
  private Button m_startServerBtn;

  @FXML
  private FontIcon m_startServerBtnIcon;

  @FXML
  private Label m_statusLabel;

  @FXML
  private Button m_themeToggleBtn;

  @FXML
  private FontIcon m_themeToggleIcon;

  @FXML
  private Button m_updateServerBtn;

  @FXML
  private FontIcon m_updateServerBtnIcon;

  @FXML
  private Label m_uptimeLabel;

  @FXML
  public void initialize() {
    GUIManager.INSTANCE.setController(this);
    ProcessManager.INSTANCE.addListener(this);
    m_serverCtrlr = new ServerController();
  }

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

  public TextArea getConsole() {
    return m_consoleField;
  }

  private void toggleButtonStates(boolean state) {
    m_updateServerBtn.setDisable(!state);
      m_startServerBtn.setDisable(!state);
  }

  @FXML
  void onUpdateServerPressed(ActionEvent event) {
    LOGGER.debug("Start/Stop Server Pressed");
    Platform.runLater(() -> {
      toggleButtonStates(false);
      m_serverCtrlr.setServerPath(m_serverPath.getText());
      m_serverCtrlr.updateServer();
    });
  }

  @FXML
  void onStartServerPressed(ActionEvent event) {
    LOGGER.debug("Start/Stop Server Pressed");
    Platform.runLater(() -> {
      if (m_serverRunning) {
        m_startServerBtnIcon.setIconLiteral("mdi2p-play");
        m_startServerBtn.setText("Start Server");
      } else {
        m_startServerBtnIcon.setIconLiteral("mdi2s-stop");
        m_startServerBtn.setText("Stop Server");
        m_serverCtrlr.setServerPath(m_serverPath.getText());
        m_serverCtrlr.startServer();
      }
      m_serverRunning = !m_serverRunning;
    });
  }

  @Override
  public void stateChanged(ChangeEvent e) {
    String[] event = ((String) e.getSource()).split(";");
    String src = event[0];
    String msg = event[1];
    switch (src) {
      case "installUpdatePZServer":
        switch (msg) {
          case "success":
          case "error":
            toggleButtonStates(true);
            break;
        }
        break;
    }
  }

}
