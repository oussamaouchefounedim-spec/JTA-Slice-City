import java.io.*;
import java.net.*;

public class MultiplayerClient{
    private String ip;
    private int attack;
    private int defense;

    public MultiplayerClient(String ip,int attack,int defense){
        this.ip=ip;
        this.attack=attack;
        this.defense=defense;
    }

    public void start() throws IOException{
        Socket socket=new Socket(ip,5000);
        BufferedReader in=new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out=new PrintWriter(socket.getOutputStream(),true);

        System.out.println(in.readLine());
        out.println(attack+" "+defense);

        String message;
        while((message=in.readLine())!=null){
            System.out.println(message);
            if(message.equals("TOUR")){
                System.out.println("Vous attaquez.");
                out.println("1");
            }
            if(message.equals("FIN")) break;
        }
        socket.close();
    }
}
