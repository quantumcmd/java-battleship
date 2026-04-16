package model;

import java.util.Arrays;

public class Ocean {
    private final Tile[][] grid;
    public static final int BOARD_SIZE = 10;

    public Ocean(){
        this.grid = new Tile[BOARD_SIZE][BOARD_SIZE];
        fillWithWater();
    }

    private void fillWithWater(){
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[i].length; j++){
                grid[i][j] = new Tile();
            }
        }
    }

    public void printGrid(){
        System.out.print(" ");
        for(int i = 0; i < grid[0].length; i++){
            System.out.print(" " + i);
        }

        System.out.println();

        for(int i = 0; i < grid.length; i++){
            System.out.print(i + " ");
            for(int j = 0; j < grid[i].length; j++){
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    private boolean isValidCoordinates(int r, int c){
        return r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE;
    }

    private boolean placementIsWithinBounds(int r, int c, int length, int horizontal){
        if(horizontal == 1){
            return c + length <= BOARD_SIZE;
        }
        return r + length <= BOARD_SIZE;
    }

    private boolean isPathClear(int r, int c, int length, int horizontal){
        for(int i = 0; i < length; i++){
            int row = (horizontal == 1) ? r : r + i;
            int col = (horizontal == 1) ? c + i : c;

            if(grid[row][col].getShip() != null) return false;
        }
        return true;
    }

    private void drawShipOnGrid(int r, int c, int length, boolean isHorizontal, Ship ship){
        for(int i = 0; i < length; i++){
            if(isHorizontal) grid[r][c+i].setShip(ship);
            else grid[r+i][c].setShip(ship);
        }
    }

    public boolean placeShip(int r, int c, int length, int horizontal, Ship ship){
        if(!isValidCoordinates(r, c)) return false;

        if(!placementIsWithinBounds(r, c, length, horizontal)) return false;

        if(!isPathClear(r, c, length, horizontal)) return false;

        drawShipOnGrid(r, c, length, (horizontal == 1), ship);
        return true;
    }

    public Tile getTileAtIndex(int r, int c){
        if(!isValidCoordinates(r, c)) return null;
        return grid[r][c];
    }
}
