package main.java.com.factories;

import main.java.com.models.WinningStrategyType;
import main.java.com.strategies.*;

public class WinningStartegyFactory {
    public static WinningStrategy getFactory(WinningStrategyType type, int n) {
        WinningStrategy strategy;
        switch (type) {
            case WinningStrategyType.ROW:
                strategy = new RowWinningStrategy(n);
                break;
            case WinningStrategyType.COLUMN:
                strategy = new ColumnWinningStrategy(n);
                break;
            case WinningStrategyType.DIAGONAL:
                strategy = new DiagonalWinningStrategy(n);
                break;
            default:
                strategy = new CornerWinningStrategy(n);
                break;

        }
        return strategy;
    }
}
