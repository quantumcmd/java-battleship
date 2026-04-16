package model;

public class Tile {
    private boolean bombed;
    private Ship ship;

    public Tile(){
        this.bombed = false;
        this.ship = null;
    }

    public boolean isBombed(){
        return bombed;
    }

    public void fireUpon(){
        bombed = true;
        if(ship != null)
            ship.takeHit();
    }

    public void setShip(Ship ship){
        this.ship = ship;
    }

    public Ship getShip(){
        return ship;
    }
}
