package model;

import java.util.ArrayList;
import java.util.Random;

public class Bot extends Player{
    Random random;
    private Difficulty difficulty;
    private ArrayList<int[]> targetsToCheck;
    private int[] firstHit;
    private Boolean isTargetingHorizontal;
    public static final int BOARD_SIZE = 10;

    public Bot(Difficulty difficulty){
        super("Machine");
        random = new Random();
        this.difficulty = difficulty;
        this.targetsToCheck = new ArrayList<>();
        placeShips();
        this.firstHit = null;
        this.isTargetingHorizontal = null;
    }

    private void placeShips(){
        for(Ship ship : super.getFleet()){
            boolean placed = false;

            while(!placed){
                ShipType shipType = ship.getShipType();
                int row = random.nextInt(BOARD_SIZE);
                int col = random.nextInt(BOARD_SIZE);
                int bool = random.nextInt(2);

                if(super.getMyOcean().placeShip(row, col, shipType.getLength(), bool, ship)) placed = true;
            }
        }
    }

    private int[] generateRandCoords(){
        int[] coords = new int[2];
        boolean validShot = false;

        while(!validShot){
            int x = random.nextInt(BOARD_SIZE);
            int y = random.nextInt(BOARD_SIZE);

            if(!super.getTrackingOcean().getTileAtIndex(x, y).isBombed()){
                coords[0] = x;
                coords[1] = y;
                validShot = true;
            }
        }
        return coords;
    }

    public void registerHit(int r, int c){

        if(firstHit == null){// 1. First time the ship is hit
            firstHit = new int[]{r, c};
            isTargetingHorizontal = null;

            if(isWithinBounds(r-1, c)) targetsToCheck.add(new int[]{r-1, c});
            if(isWithinBounds(r, c+1)) targetsToCheck.add(new int[]{r, c+1});
            if(isWithinBounds(r+1, c)) targetsToCheck.add(new int[]{r+1, c});
            if(isWithinBounds(r, c-1)) targetsToCheck.add(new int[]{r, c-1});
        } else{
            if(r == firstHit[0])
                isTargetingHorizontal = true;
            else if(r == firstHit[1])
                isTargetingHorizontal = false;

            ArrayList<int[]> filteredTargets = new ArrayList<>();
            for(int[] target : targetsToCheck){
                if(isTargetingHorizontal && target[0] == firstHit[0])
                    filteredTargets.add(target);
                else if(!isTargetingHorizontal && target[1] == firstHit[1])
                    filteredTargets.add(target);
            }
            targetsToCheck = filteredTargets;
            if(isTargetingHorizontal){
                if(isWithinBounds(r, c+1)) targetsToCheck.add(new int[]{r, c+1});
                if(isWithinBounds(r, c-1)) targetsToCheck.add(new int[]{r, c-1});
            } else{
                if(isWithinBounds(r-1, c)) targetsToCheck.add(new int[]{r-1, c});
                if(isWithinBounds(r+1, c)) targetsToCheck.add(new int[]{r+1, c});
            }
        }

    }

    private boolean isWithinBounds(int r, int c){
        return r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE;
    }

    public int[] coordsBasedOnDifficulty(){
        if(difficulty == Difficulty.EASY)
            return generateRandCoords();
        while(!targetsToCheck.isEmpty()){
            int[] currentCoords = targetsToCheck.remove(0);
            int x = currentCoords[0];
            int y = currentCoords[1];
            if(!super.getTrackingOcean().getTileAtIndex(x, y).isBombed())
                return currentCoords;
         }
        return generateRandCoords();
    }

    public void clearHistory(){
        this.targetsToCheck.clear();
        this.firstHit = null;
        this.isTargetingHorizontal = null;
    }

}
