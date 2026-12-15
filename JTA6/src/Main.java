import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner clavier=new Scanner(System.in);
        Game jeu=new Game(clavier);
        jeu.start();
    }
}
