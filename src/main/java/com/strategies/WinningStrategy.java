package main.java.com.strategies;

import main.java.com.models.Move;

public interface WinningStrategy {
    public boolean checkWinner(Move move, int n);
}
