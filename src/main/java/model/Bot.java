package model;

import java.util.Random;

public class Bot extends Player{
    Random random;

    public Bot(){
        super("Machine");
        random = new Random();
    }
}
