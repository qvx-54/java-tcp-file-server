package dev.fileserver;

public class Main {

    public static void main(String[] args) {
        FileServer server = new FileServer(8088);
        server.start();
    }
}
