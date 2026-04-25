package logic;

import model.AttackResult;
import model.Bot;
import model.Difficulty;
import model.Player;
import ui.UserInterface;

public class Game {
    private UserInterface ui;
    private Player human;
    private Bot bot;
    private final int sinkPoints = 50;
    private final int hitPoints = 10;

    public Game(UserInterface ui){
        this.ui = ui;
        this.human = new Player("Human");
        this.bot = new Bot(ui.askForDifficulty());
    }

    public void start() {
        ui.printGreetings();
        ui.askToPlaceShips(this.human);
        gameLoop();
    }

    public void gameLoop(){
        while(!human.hasLost() && !bot.hasLost()){
            humanTurn();

            printScores();
            if(bot.hasLost()) break;

            botTurn();
            printScores();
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
                case SUNK:
                    System.out.println("SHIP SUNK!");
                    human.addScore(sinkPoints);
                    human.recordShot(humanAttack[0], humanAttack[1], true);
                    validTurn = true;
                    break;
                case HIT:
                    System.out.println("BOOM! Direct Hit!");
                    human.addScore(hitPoints);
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

        int[] botAttack = bot.coordsBasedOnDifficulty();
        AttackResult botResult = human.receiveAttack(botAttack[0], botAttack[1]);

        if(botResult == AttackResult.SUNK){
            System.out.println("WARNING! Bot has sunk your ship at (" + botAttack[0] + ", " + botAttack[1] + ")");
            bot.recordShot(botAttack[0], botAttack[1], true);
            bot.addScore(sinkPoints);
            bot.clearHistory();

            return;
        }

        if(botResult == AttackResult.HIT){
            System.out.println("WARNING! Bot hit your ship at (" + botAttack[0] + ", " + botAttack[1] + ")");
            bot.recordShot(botAttack[0], botAttack[1], true);
            bot.addScore(hitPoints);
            bot.registerHit(botAttack[0], botAttack[1]);
        } else if(botResult == AttackResult.MISS){
            System.out.println("PHEW! The bot missed");
            bot.recordShot(botAttack[0], botAttack[1], false);
        }
    }

    private void printScores(){
        System.out.println("=== YOUR SCORE: " + human.getScore() + " ::: BOT'S SCORE: " + bot.getScore() + " ===");
    }
}
