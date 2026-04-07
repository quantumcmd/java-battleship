package logic;

import ui.UserInterface;

import java.util.Scanner;

public class Main {
    static void main(String[] args){

        Game game = new Game(new UserInterface(new Scanner(System.in)));
        game.start();
    }
}
