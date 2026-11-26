package main.java.com.factories;

import main.java.com.models.DifficultyType;
import main.java.com.strategies.DifficultyLevelStrategy;
import main.java.com.strategies.EasyDifficultyLevelStrategy;
import main.java.com.strategies.HardDifficultyLevelStrategy;
import main.java.com.strategies.MediumDifficultyLevelStrategy;

public class DifficultyLevelFactory {

    public static DifficultyLevelStrategy getFactory(DifficultyType type) {
        DifficultyLevelStrategy strategy;
        switch (type) {
            case DifficultyType.EASY:
                strategy = new EasyDifficultyLevelStrategy();
                break;
            case DifficultyType.MEDIUM:
                strategy = new MediumDifficultyLevelStrategy();
                break;
            default:
                strategy = new HardDifficultyLevelStrategy();
                break;

        }
        return strategy;
    }
}
