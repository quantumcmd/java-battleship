package model;

public class Player {
    private String name;
    private Ocean myOcean;
    private Ocean trackingOcean;
    private Ship[] fleet;
    private int score;
    public static final int BOARD_SIZE = 10;

    public Player(String name){
        this.name = name;
        this.fleet = new Ship[5];
        this.myOcean = new Ocean();
        this.trackingOcean = new Ocean();
        initFleet();
        this.score = 0;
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

    public AttackResult receiveAttack(int r, int c){
        if(!isValidCoordinates(r, c)) return AttackResult.INVALID;

        char symbol = myOcean.getSymbolAtIndex(r, c);
        if(symbol >= '0' && symbol <= '4'){
            myOcean.setSymbolAtIndex(r, c, 'X');
            int shipIndex = symbol - '0';
            fleet[shipIndex].takeHit();

            Ship sh = fleet[shipIndex];
            if(sh.isSunk())
                return AttackResult.SUNK;
            else
                return AttackResult.HIT;
        } else if(symbol == '~'){
            myOcean.setSymbolAtIndex(r, c, 'S');
            return AttackResult.MISS;
        }
        return AttackResult.ALREADY_SHOT;
    }

    private boolean isValidCoordinates(int r, int c){
        return r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE;
    }

    public void recordShot(int r, int c, boolean wasHit){
        char symbol = (wasHit) ? 'X' : 'S';
        trackingOcean.setSymbolAtIndex(r, c, symbol);
    }

    public int getScore(){
        return this.score;
    }

    public void addScore(int points){
        score += points;
    }
}
