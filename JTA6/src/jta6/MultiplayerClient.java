package jta6;

import java.io.*;
import java.net.*;

@SuppressWarnings("java:S106") // Le client multijoueur échange avec le joueur via la console.
public class MultiplayerClient {
    private final String ip;
    private final int attack;
    private final int defense;

    public MultiplayerClient(String ip, int attack, int defense) {
        this.ip = ip;
        this.attack = Math.max(0, attack);
        this.defense = Math.max(0, defense);
    }

    public void start() throws IOException {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(ip, 5000), 5000);
            socket.setSoTimeout(0);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader clavier = new BufferedReader(new InputStreamReader(System.in));

            System.out.println(in.readLine());
            out.println(attack + " " + defense);

            String message;
            while ((message = in.readLine()) != null) {
                System.out.println(message);
                if (message.equals("TOUR")) {
                    System.out.println("1. Attaquer | 0. Abandonner");
                    System.out.print("Votre choix: ");
                    String action = clavier.readLine();
                    if (!"0".equals(action)) action = "1";
                    out.println(action);
                } else if (message.equals("FIN")) {
                    break;
                }
            }
        }
    }
}
