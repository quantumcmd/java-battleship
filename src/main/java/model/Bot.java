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
}
