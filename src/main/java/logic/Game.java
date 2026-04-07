package logic;

import model.AttackResult;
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

        boolean validTurn = false;
        while(!validTurn){
            int[] humanAttack = ui.askForCoodinates();

            AttackResult result = bot.receiveAttack(humanAttack[0], humanAttack[1]);
            switch (result){
                case HIT:
                    System.out.println("BOOM! Direct Hit!");
                    human.recordShot(humanAttack[0], humanAttack[1], true);
                    validTurn = true;
                    break;
                case MISS:
                    System.out.println("SPLASH. You Missed.");
                    human.recordShot(humanAttack[0], humanAttack[1], false);
                    validTurn = true;
                    break;
                case ALREADY_SHOT:
                    System.out.println("Captain, we already fired at those coordinates!");
                    break;
                case INVALID:
                    System.out.println("Those coordinates are off the map. Try again!");
                    break;
            }
        }
    }
}
