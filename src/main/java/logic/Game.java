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
        ui.printGreetings();
        ui.askToPlaceShips(this.human);
        gameLoop();
    }

    public void gameLoop(){
        while(!human.hasLost() && !bot.hasLost()){
            humanTurn();

            if(bot.hasLost()) break;

            botTurn();
        }

        if(human.hasLost())
            System.out.println("DEFEAT! The bot destroyed your fleet");
        else
            System.out.println("VICTORY! You destroyed the bot!");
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

    private void botTurn(){
        System.out.println("\n=== Bot is firing... ===");

        try{
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        int[] botAttack = bot.generateRandCoords();
        AttackResult botResult = human.receiveAttack(botAttack[0], botAttack[1]);

        if(botResult == AttackResult.HIT){
            System.out.println("WARNING! Bot hit your ship at (" + botAttack[0] + ", " + botAttack[1] + ")");
            bot.recordShot(botAttack[0], botAttack[1], true);
        } else if(botResult == AttackResult.MISS){
            System.out.println("PHEW! The bot missed");
            bot.recordShot(botAttack[0], botAttack[1], false);
        }
    }
}
