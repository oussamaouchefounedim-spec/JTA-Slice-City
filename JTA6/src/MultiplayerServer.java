import java.io.*;
import java.net.*;

public class MultiplayerServer{
    public void start() throws IOException{
        ServerSocket server=new ServerSocket(5000);
        System.out.println("Serveur lance. En attente des joueurs...");

        Socket player1=server.accept();
        System.out.println("Joueur 1 connecte.");
        Socket player2=server.accept();
        System.out.println("Joueur 2 connecte.");

        BufferedReader in1=new BufferedReader(new InputStreamReader(player1.getInputStream()));
        BufferedReader in2=new BufferedReader(new InputStreamReader(player2.getInputStream()));
        PrintWriter out1=new PrintWriter(player1.getOutputStream(),true);
        PrintWriter out2=new PrintWriter(player2.getOutputStream(),true);

        out1.println("Envoyez vos statistiques.");
        out2.println("Envoyez vos statistiques.");

        String stats1=in1.readLine();
        String stats2=in2.readLine();

        int attack1=getNumber(stats1,0);
        int defense1=getNumber(stats1,1);
        int attack2=getNumber(stats2,0);
        int defense2=getNumber(stats2,1);

        int life1=100;
        int life2=100;
        boolean turn1=true;

        while(life1>0 && life2>0){
            if(turn1){
                out1.println("TOUR");
                out2.println("ATTENTE");
                String action=in1.readLine();
                if(action==null || action.equals("0")) break;
                int damage=attack1-defense2;
                if(damage<0) damage=0;
                life2=life2-damage;
            }
            else{
                out2.println("TOUR");
                out1.println("ATTENTE");
                String action=in2.readLine();
                if(action==null || action.equals("0")) break;
                int damage=attack2-defense1;
                if(damage<0) damage=0;
                life1=life1-damage;
            }

            if(life1<0) life1=0;
            if(life2<0) life2=0;
            out1.println("Vies: joueur 1="+life1+" joueur 2="+life2);
            out2.println("Vies: joueur 1="+life1+" joueur 2="+life2);
            turn1=!turn1;
        }

        out1.println("FIN");
        out2.println("FIN");
        player1.close();
        player2.close();
        server.close();
        System.out.println("Combat termine.");
    }

    private int getNumber(String text,int position){
        try{return Integer.parseInt(text.split(" ")[position]);}
        catch(Exception e){return 0;}
    }
}
