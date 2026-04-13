package model;

import java.util.ArrayList;
import java.util.Random;

public class Bot extends Player{
    Random random;
    private Difficulty difficulty;
    private ArrayList<int[]> targetsToCheck;

    public Bot(Difficulty difficulty){
        super("Machine");
        random = new Random();
        this.difficulty = difficulty;
        this.targetsToCheck = new ArrayList<>();
        placeShips();
    }

    private void placeShips(){
        for(Ship ship : super.getFleet()){
            boolean placed = false;

            while(!placed){
                ShipType shipType = ship.getShipType();
                int row = random.nextInt(10);
                int col = random.nextInt(10);
                int bool = random.nextInt(2);

                if(super.getMyOcean().placeShip(row, col, bool, shipType)) placed = true;
            }
        }
    }

    private int[] generateRandCoords(){
        int[] coords = new int[2];
        boolean validShot = false;

        while(!validShot){
            int x = random.nextInt(10);
            int y = random.nextInt(10);

            if(super.getTrackingOcean().getSymbolAtIndex(x, y) == '~'){
                coords[0] = x;
                coords[1] = y;
                validShot = true;
            }
        }
        return coords;
    }

    public void registerHit(int r, int c){
        if(isWithinBounds(r-1, c)) targetsToCheck.add(new int[]{r-1, c});
        if(isWithinBounds(r, c+1)) targetsToCheck.add(new int[]{r, c+1});
        if(isWithinBounds(r+1, c)) targetsToCheck.add(new int[]{r+1, c});
        if(isWithinBounds(r, c-1)) targetsToCheck.add(new int[]{r, c-1});
    }

    private boolean isWithinBounds(int r, int c){
        return r >= 0 && r < 10 && c >= 0 && c < 10;
    }

    public int[] coordsBasedOnDifficulty(){
        if(difficulty == Difficulty.EASY)
            return generateRandCoords();
        while(!targetsToCheck.isEmpty()){
            int[] currentCoords = targetsToCheck.remove(0);
            int x = currentCoords[0];
            int y = currentCoords[1];
            if(super.getTrackingOcean().getSymbolAtIndex(x, y) == '~')
                return currentCoords;
         }
        return generateRandCoords();
    }

    public void clearHistory(){
        this.targetsToCheck.clear();
    }

}
