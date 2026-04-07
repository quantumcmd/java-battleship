package logic;

import model.Bot;
import model.Player;
import ui.UserInterface;

public class Game {
    private UserInterface ui;
    private Player human;
    private Bot bot;

    public Game(UserInterface ui){
        this.ui = ui;
        this.human = new Player("Human");
        this.bot = new Bot();
    }

    public void start() {

    }

    public void gameLoop(){
        while(!human.hasLost() && !bot.hasLost()){
            humanTurn();
        }
    }

    private void humanTurn() {
        System.out.println("\n=== " + human.getName() + "'s turn ===");
        ui.printBoardsSideBySide(human.getMyOcean(), human.getTrackingOcean());
    }
}
