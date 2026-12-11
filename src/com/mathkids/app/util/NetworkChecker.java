package com.mathkids.app.util;

import java.net.InetSocketAddress;
import java.net.Socket;

public class NetworkChecker {
    private static final String HOST_SERVER = "8.8.8.8"; // Atau IP Server MySQL Anda
    private static final int PORT = 53;
    private static final int TIMEOUT_MS = 2000;

    public static boolean isOnline() {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(HOST_SERVER, PORT), TIMEOUT_MS);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}