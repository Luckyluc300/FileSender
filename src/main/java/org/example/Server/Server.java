package org.example.Server;

import org.example.App;
import org.example.Utils.Logger;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.SocketAddress;

public class Server {

    public final ServerSocket serverSocket;

    public Status status = Status.OFFLINE;
    public Integer port;

    public Server() {
        try {
            serverSocket = new ServerSocket();
        } catch (IOException e) {
            App.LOGGER.log("Couldn't initialize websocket server", Logger.LogSeverity.ERROR);
            throw new RuntimeException(e);
        }
    }

    public void startServer() {
        if (port == null) {
            App.LOGGER.log("Cannot start server, port was not specified", Logger.LogSeverity.WARN);
            return;
        }

    }

    public enum Status {
        ONLINE,
        OFFLINE
    }
}
