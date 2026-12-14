package dev.fileserver;

import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class FileServer {

    private int port;

    public FileServer(int port) {
        this.port = port;
    }

    public void start() {
        try {
            ServerSocket server = new ServerSocket(port);
            System.out.println("Server started on port: " + port);

            while(true) {
                Socket client = server.accept(); // Server nimmt Verbindung von Client an
                System.out.println("Client connected: " + client.getInetAddress());
                File file = new File("downloads/test.txt");
                FileInputStream fis = new FileInputStream(file);
                OutputStream ops = client.getOutputStream();
                fis.transferTo(ops);
                fis.close();
                ops.flush();
                client.close();
                System.out.println("Datei gesendet!!!!!!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
