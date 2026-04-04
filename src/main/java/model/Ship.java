package model;

public class Ship {
    private final ShipType shipType;
    private int health;

    public Ship(ShipType shipType){
        this.shipType = shipType;
        this.health = shipType.getLength();
    }

    public void takeHit(){
        if(this.health > 0)
            this.health --;
    }

    public boolean isSunk(){
        return this.health == 0;
    }

    public ShipType getShipType(){
        return this.shipType;
    }
}
