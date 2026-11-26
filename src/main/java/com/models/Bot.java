package main.java.com.models;

import main.java.com.factories.DifficultyLevelFactory;
import main.java.com.strategies.DifficultyLevelStrategy;

public class Bot extends Player {
    private DifficultyType difficultType;
    private DifficultyLevelStrategy difficultStrategy;

    public Bot(DifficultyType difficultType) {
        // char ch = scanner.next().charAt(0);
        // Symbol sy = new Symbol();
        // sy.setSymbol(ch);
        // this.setSymbol(sy);
        this.difficultStrategy = DifficultyLevelFactory.getFactory(difficultType);

    }

    public Move makeMove(Board board) {
        Move move = this.difficultStrategy.makeMove(board, this.getSymbol());
        System.out.println("Move " + move);
        move.setPlayer(this);
        return move;
    }

    public DifficultyType getDifficultType() {
        return difficultType;
    }

    public void setDifficultType(DifficultyType difficultType) {
        this.difficultType = difficultType;
    }

    public DifficultyLevelStrategy getDifficultStrategy() {
        return difficultStrategy;
    }

    public void setDifficultStrategy(DifficultyLevelStrategy difficultStrategy) {
        this.difficultStrategy = difficultStrategy;
    }
}
