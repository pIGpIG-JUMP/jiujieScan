package org.apache.log4j.net;

import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.apache.log4j.xml.DOMConfigurator;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleSocketServer {
    static Logger cat;
    static /* synthetic */ Class class$org$apache$log4j$net$SimpleSocketServer;
    static int port;

    static /* synthetic */ Class class$(String x0) {
        try {
            return Class.forName(x0);
        } catch (ClassNotFoundException x1) {
            throw new NoClassDefFoundError(x1.getMessage());
        }
    }

    static {
        Class clsClass$ = class$org$apache$log4j$net$SimpleSocketServer;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.log4j.net.SimpleSocketServer");
            class$org$apache$log4j$net$SimpleSocketServer = clsClass$;
        }
        cat = Logger.getLogger(clsClass$);
    }

    public static void main(String[] argv) {
        if (argv.length == 2) {
            init(argv[0], argv[1]);
        } else {
            usage("Wrong number of arguments.");
        }
        try {
            cat.info(new StringBuffer().append("Listening on port ").append(port).toString());
            ServerSocket serverSocket = new ServerSocket(port);
            while (true) {
                cat.info("Waiting to accept a new client.");
                Socket socket = serverSocket.accept();
                cat.info(new StringBuffer().append("Connected to client at ").append(socket.getInetAddress()).toString());
                cat.info("Starting new socket node.");
                new Thread(new SocketNode(socket, LogManager.getLoggerRepository())).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void usage(String msg) {
        System.err.println(msg);
        PrintStream printStream = System.err;
        StringBuffer stringBufferAppend = new StringBuffer().append("Usage: java ");
        Class clsClass$ = class$org$apache$log4j$net$SimpleSocketServer;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.log4j.net.SimpleSocketServer");
            class$org$apache$log4j$net$SimpleSocketServer = clsClass$;
        }
        printStream.println(stringBufferAppend.append(clsClass$.getName()).append(" port configFile").toString());
        System.exit(1);
    }

    static void init(String portStr, String configFile) {
        try {
            port = Integer.parseInt(portStr);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            usage(new StringBuffer().append("Could not interpret port number [").append(portStr).append("].").toString());
        }
        if (configFile.endsWith(".xml")) {
            new DOMConfigurator();
            DOMConfigurator.configure(configFile);
        } else {
            new PropertyConfigurator();
            PropertyConfigurator.configure(configFile);
        }
    }
}
