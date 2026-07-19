package org.apache.log4j.varia;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.Socket;
import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;

/* JADX INFO: loaded from: classes6.dex */
public class Roller {
    static Logger cat;
    static /* synthetic */ Class class$org$apache$log4j$varia$Roller;
    static String host;
    static int port;

    static /* synthetic */ Class class$(String x0) {
        try {
            return Class.forName(x0);
        } catch (ClassNotFoundException x1) {
            throw new NoClassDefFoundError(x1.getMessage());
        }
    }

    static {
        Class clsClass$ = class$org$apache$log4j$varia$Roller;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.log4j.varia.Roller");
            class$org$apache$log4j$varia$Roller = clsClass$;
        }
        cat = Logger.getLogger(clsClass$);
    }

    Roller() {
    }

    public static void main(String[] argv) {
        BasicConfigurator.configure();
        if (argv.length == 2) {
            init(argv[0], argv[1]);
        } else {
            usage("Wrong number of arguments.");
        }
        roll();
    }

    static void usage(String msg) {
        System.err.println(msg);
        PrintStream printStream = System.err;
        StringBuffer stringBufferAppend = new StringBuffer().append("Usage: java ");
        Class clsClass$ = class$org$apache$log4j$varia$Roller;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.log4j.varia.Roller");
            class$org$apache$log4j$varia$Roller = clsClass$;
        }
        printStream.println(stringBufferAppend.append(clsClass$.getName()).append("host_name port_number").toString());
        System.exit(1);
    }

    static void init(String hostArg, String portArg) {
        host = hostArg;
        try {
            port = Integer.parseInt(portArg);
        } catch (NumberFormatException e) {
            usage(new StringBuffer().append("Second argument ").append(portArg).append(" is not a valid integer.").toString());
        }
    }

    static void roll() {
        try {
            Socket socket = new Socket(host, port);
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            dos.writeUTF(ExternallyRolledFileAppender.ROLL_OVER);
            String rc = dis.readUTF();
            if (ExternallyRolledFileAppender.f364OK.equals(rc)) {
                cat.info("Roll over signal acknowledged by remote appender.");
            } else {
                cat.warn(new StringBuffer().append("Unexpected return code ").append(rc).append(" from remote entity.").toString());
                System.exit(2);
            }
        } catch (IOException e) {
            cat.error(new StringBuffer().append("Could not send roll signal on host ").append(host).append(" port ").append(port).append(" .").toString(), e);
            System.exit(2);
        }
        System.exit(0);
    }
}
