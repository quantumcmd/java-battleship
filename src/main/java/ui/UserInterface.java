package ui;

import model.*;

import java.util.Scanner;

public class UserInterface {
    private final Scanner scanner;
    public static final int BOARD_SIZE = 10;

    public UserInterface(Scanner scanner){
        this.scanner = scanner;
    }

    public void printGreetings(){
        System.out.println("=======================================================");
        System.out.println("========== WELCOME TO THE CLI BATTLESHIP GAME =========");
        System.out.println("=======================================================");
    }

    public void askToPlaceShips(Player human){
        Ocean humanOcean = human.getMyOcean();

        for(Ship ship : human.getFleet()){
            ShipType shipType = ship.getShipType();
            printOcean(humanOcean, false);

            boolean placed = false;
            while(!placed){
                System.out.println("Enter the coordinates for your " + shipType.name() + ". Format: [ROW, COLUMN, TRUE/FALSE(HORIZONTAL)]");
                String input = scanner.nextLine();
                int[] values = convertIntoRowAndColumn(input);
                if(humanOcean.placeShip(values[0], values[1], shipType.getLength(),
                        values[2], ship)) placed = true;

                else System.out.println("ERROR: Invalid placement, try again");
            }
        }
        printOcean(humanOcean, true);
    }

    private int[] convertIntoRowAndColumn(String input) {
        String[] parts = input.split(",");
        int[] coords = new int[3];

        int row;
        int col;
        boolean horizontal;

        try{
            row = Integer.parseInt(parts[0].trim());
            col = Integer.parseInt(parts[1].trim());
            horizontal = Boolean.parseBoolean(parts[2].trim());

            int orientation = (horizontal) ? 1 : 0;

            coords[0] = row;
            coords[1] = col;
            coords[2] = orientation;
        } catch (NumberFormatException e){
            System.out.println(e.getMessage());
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
        return coords;
    }

    public int[] askForCoodinates() {
        System.out.println("Enter a coordinate. Format [x,y]");
        String input = scanner.nextLine();
        return cleanCoordinateInput(input);
    }

    private int[] cleanCoordinateInput(String input) {
        int[] coords = new int[2];

        String[] parts = input.split(",");

        try {
            coords[0] = Integer.parseInt(parts[0].trim());
            coords[1] = Integer.parseInt(parts[1].trim());
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return coords;
    }

    public void printBoardsSideBySide(Ocean myOcean, Ocean trackingOcean) {
        System.out.println("        MY FLEET                    TRACKING RADAR");

        System.out.println("   0 1 2 3 4 5 6 7 8 9          0 1 2 3 4 5 6 7 8 9");

        for (int r = 0; r < BOARD_SIZE; r++) {

            System.out.print(r + "  ");
            for (int c = 0; c < BOARD_SIZE; c++) {
                System.out.print(getTileChar(myOcean.getTileAtIndex(r, c), false) + " ");
            }

            System.out.print("      ");

            System.out.print(r + "  ");
            for (int c = 0; c < BOARD_SIZE; c++) {
                System.out.print(getTileChar(trackingOcean.getTileAtIndex(r, c), true) + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public Difficulty askForDifficulty(){
        System.out.println("What level of difficulty do you want the bot?");
        System.out.println("[1] -> EASY ; [2] -> HARD");
        try{
            int input = Integer.parseInt(scanner.nextLine().trim());
            if(input == 2)
                return Difficulty.HARD;
        } catch(Exception e){
            System.out.println("ERROR: " + e.getMessage() + ".\nDefaulting to EASY...");
        }
        return Difficulty.EASY;
    }

    private char getTileChar(Tile tile, boolean hideUnbombedShips){
        if(tile.isBombed() && tile.getShip() != null)
            return 'X';
        else if(tile.isBombed() && tile.getShip() == null)
            return 'S';
        else if(!tile.isBombed() && tile.getShip() != null && !hideUnbombedShips)
            return (char) ('0' + tile.getShip().getShipType().ordinal());
        return '~';
    }

    public void printOcean(Ocean ocean, boolean hideUnbombedShip){
        System.out.println("   0 1 2 3 4 5 6 7 8 9");
        for(int r = 0; r < ocean.getOceanLength(); r++){
            System.out.print(r + "  ");
            for(int c = 0; c < ocean.getOceanLength(); c++){
                Tile tile = ocean.getTileAtIndex(r, c);
                System.out.print(getTileChar(tile, hideUnbombedShip) + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
