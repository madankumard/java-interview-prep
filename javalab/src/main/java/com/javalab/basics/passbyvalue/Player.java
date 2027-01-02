package com.javalab.basics.passbyvalue;

public class Player {

    private final String name;
    private int score;

    public Player(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public void addPoints(int points) {
        score += points;
    }

    @Override
    public String toString() {
        return name + " " + score;
    }
}
