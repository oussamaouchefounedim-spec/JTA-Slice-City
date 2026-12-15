package jta6;

import java.util.Scanner;

public class Main{
    @SuppressWarnings("java:S1172") // La signature est imposée par la JVM.
    public static void main(String[] args){
        try (Scanner clavier = new Scanner(System.in)) {
            Game jeu = new Game(clavier);
            jeu.start();
        }
    }
}
