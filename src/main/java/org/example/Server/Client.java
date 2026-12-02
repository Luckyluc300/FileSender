package org.example.Server;

import java.io.IOException;
import java.net.Socket;

public class Client {
    public Socket socket;
    public Client[] client = new Client[]{};

    public Client(String address, int port, String name) throws IOException {
        socket = new Socket(address,port);
    }
}
