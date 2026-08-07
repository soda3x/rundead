package com.soda3x.rundead.client.server;

import com.soda3x.rundead.client.process.ProcessManager;
import com.soda3x.rundead.client.utils.RundeadUtils;

public class ServerController {

  private final String m_steamCmdPath;
  private final String m_steamCmdBin;
  private String m_serverPath;

  public ServerController() {
    m_steamCmdPath = RundeadUtils.getAppDirectory(this.getClass()).toString();
    m_steamCmdBin = m_steamCmdPath + "/steamcmd.exe";
  }

  public void setServerPath(String path) {
    m_serverPath = path;
  }

  public void updateServer() {
    if (!ProcessManager.INSTANCE.isSteamCmdInstalled(m_steamCmdPath)) {
      ProcessManager.INSTANCE.setupSteamCmd(m_steamCmdBin);
    }
    ProcessManager.INSTANCE.installUpdatePZServer(m_steamCmdBin, m_serverPath);
  }

  public void startServer() {

  }
}
