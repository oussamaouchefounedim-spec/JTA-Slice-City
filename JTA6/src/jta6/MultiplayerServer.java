package jta6;

import java.io.*;
import java.net.*;

@SuppressWarnings("java:S106") // Les informations du serveur sont destinées à la console.
public class MultiplayerServer {
    public void start() throws IOException {
        try (ServerSocket server = new ServerSocket(5000)) {
            System.out.println("Serveur lance sur le port 5000. En attente de deux joueurs...");
            try (Socket player1 = server.accept(); Socket player2 = server.accept()) {
                player1.setSoTimeout(120000);
                player2.setSoTimeout(120000);

                BufferedReader in1 = new BufferedReader(new InputStreamReader(player1.getInputStream()));
                BufferedReader in2 = new BufferedReader(new InputStreamReader(player2.getInputStream()));
                PrintWriter out1 = new PrintWriter(player1.getOutputStream(), true);
                PrintWriter out2 = new PrintWriter(player2.getOutputStream(), true);

                out1.println("Bienvenue joueur 1. Envoyez vos statistiques.");
                out2.println("Bienvenue joueur 2. Envoyez vos statistiques.");

                int[] stats1 = readStats(in1.readLine());
                int[] stats2 = readStats(in2.readLine());
                int life1 = 100;
                int life2 = 100;
                boolean turn1 = true;

                out1.println("Combat PvP commence !");
                out2.println("Combat PvP commence !");

                while (life1 > 0 && life2 > 0) {
                    PrintWriter currentOut = turn1 ? out1 : out2;
                    PrintWriter otherOut = turn1 ? out2 : out1;
                    BufferedReader currentIn = turn1 ? in1 : in2;
                    int attacker = turn1 ? stats1[0] : stats2[0];
                    int defender = turn1 ? stats2[1] : stats1[1];

                    currentOut.println("TOUR");
                    otherOut.println("ATTENTE");
                    String action = currentIn.readLine();
                    if (action == null || action.trim().equals("0")) {
                        out1.println("Un joueur a abandonne.");
                        out2.println("Un joueur a abandonne.");
                        break;
                    }

                    int damage = Math.max(0, attacker - defender);
                    if (turn1) life2 = Math.max(0, life2 - damage);
                    else life1 = Math.max(0, life1 - damage);

                    String status = "Degats: " + damage + " | Vies: joueur 1=" + life1 + " / joueur 2=" + life2;
                    out1.println(status);
                    out2.println(status);
                    turn1 = !turn1;
                }

                if (life1 == 0) {
                    out1.println("DEFAITE");
                    out2.println("VICTOIRE");
                } else if (life2 == 0) {
                    out1.println("VICTOIRE");
                    out2.println("DEFAITE");
                }
                out1.println("FIN");
                out2.println("FIN");
                System.out.println("Combat termine.");
            }
        }
    }

    private int[] readStats(String text) {
        if (text == null) return new int[] {1, 0};
        try {
            String[] values = text.trim().split("\\s+");
            if (values.length < 2) throw new IllegalArgumentException();
            return new int[] {Math.max(0, Integer.parseInt(values[0])),
                              Math.max(0, Integer.parseInt(values[1]))};
        } catch (IllegalArgumentException e) {
            return new int[] {1, 0};
        }
    }
}
