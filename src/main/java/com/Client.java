package main.java.com;

import main.java.com.models.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            List<WinningStrategyType> types = new ArrayList<>();
            types.add(WinningStrategyType.COLUMN);
            types.add(WinningStrategyType.ROW);
            types.add(WinningStrategyType.DIAGONAL);
            Player player1 = new Human();
            Symbol symbol = new Symbol();
            symbol.setSymbol('X');
            player1.setName("Player 1");
            player1.setSymbol(symbol);
            Player player2 = new Bot(DifficultyType.EASY);
            Symbol symbol1 = new Symbol();
            symbol1.setSymbol('O');
            player2.setName("Bot");
            player2.setSymbol(symbol1);
            List<Player> players = List.of(player1, player2);
            Game.GameBuilder gameBuilder = new Game.GameBuilder();
            Game game = gameBuilder.setDimension(3).setWiningStrategyList(types).setPlayers(players).build();
            while (game.getState() == GameState.IN_PROGRESS) {
                game.displayBoard();
                game.makeMove();
                System.out.println("Do you want to undo the previous move? (Y/N)");
                String choice = scanner.nextLine();
                if (choice.equalsIgnoreCase("Y")) {
                    game.undoLastMove();
                }
            }
            game.displayBoard();
            if (game.getState() == GameState.WIN) {
                System.out.println(game.getWinner().getName() + " has won the game!");
            } else {
                System.out.println("Game is a draw!");
            }
        } catch (Exception e) {
            System.out.println("Error is happened " + e.getMessage());
        }
    }
}
