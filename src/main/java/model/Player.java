package model;

public class Player {
    private String name;
    private Ocean myOcean;
    private Ocean trackingOcean;
    private Ship[] fleet;

    public Player(String name){
        this.name = name;
        this.fleet = new Ship[5];
        this.myOcean = new Ocean();
        this.trackingOcean = new Ocean();
        initFleet();
    }

    public String getName(){
        return name;
    }

    private void initFleet(){
        fleet[0] = new Ship(ShipType.CARRIER);
        fleet[1] = new Ship(ShipType.BATTLESHIP);
        fleet[2] = new Ship(ShipType.CRUISER);
        fleet[3] = new Ship(ShipType.SUBMARINE);
        fleet[4] = new Ship(ShipType.DESTROYER);
    }

    public Ship[] getFleet() {
        return fleet;
    }

    public Ocean getMyOcean() {
        return myOcean;
    }

    public Ocean getTrackingOcean() {
        return trackingOcean;
    }

    public boolean hasLost(){
        for(Ship ship : fleet){
            if(!ship.isSunk()) return false;
        }
        return true;
    }
}
