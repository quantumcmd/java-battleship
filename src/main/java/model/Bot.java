package model;

import java.util.Random;

public class Bot extends Player{
    Random random;
    private static int tries = 0;

    public Bot(){
        super("Machine");
        random = new Random();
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

    public int[] generateRandCoords(){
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
}
