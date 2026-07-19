package org.apache.log4j.varia;

import java.net.ServerSocket;
import java.net.Socket;
import org.apache.log4j.helpers.LogLog;

/* JADX INFO: compiled from: ExternallyRolledFileAppender.java */
/* JADX INFO: loaded from: classes6.dex */
class HUP extends Thread {

    /* JADX INFO: renamed from: er */
    ExternallyRolledFileAppender f365er;
    int port;

    HUP(ExternallyRolledFileAppender er, int port) {
        this.f365er = er;
        this.port = port;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (!isInterrupted()) {
            try {
                ServerSocket serverSocket = new ServerSocket(this.port);
                while (true) {
                    Socket socket = serverSocket.accept();
                    LogLog.debug(new StringBuffer().append("Connected to client at ").append(socket.getInetAddress()).toString());
                    new Thread(new HUPNode(socket, this.f365er)).start();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
