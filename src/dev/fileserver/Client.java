package dev.fileserver;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;

public class Client {


    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("127.0.0.1", 8088);

        System.out.println("Mit Server verbunden!");

        InputStream in = socket.getInputStream();
        FileOutputStream fos = new FileOutputStream("output/test.txt");

        in.transferTo(fos);

        fos.close();
        socket.close();

        System.out.println("Datei empfangen!");
    }
}
