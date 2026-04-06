package model;

import java.util.Arrays;

public class Ocean {
    private final char[][] grid;

    public Ocean(){
        this.grid = new char[10][10];
        fillWithWater();
    }

    private void fillWithWater(){
        for(char[] cell : grid){
            Arrays.fill(cell, '~');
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
                System.out.println(grid[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
