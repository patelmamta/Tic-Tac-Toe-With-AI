package main.java.com.models;

import javax.management.InvalidAttributeValueException;
import main.java.com.factories.WinningStartegyFactory;
import main.java.com.strategies.WinningStrategy;
import java.util.ArrayList;
import java.util.List;

public class Game {
    private Board board;
    private List<Player> players;
    private int nextPlayerIndex;
    private List<WinningStrategy> winingStrategyList;
    private GameState state;
    private Player winner;
    private List<Move> moves;

    private Game(GameBuilder gameBuilder) {
        Board board = new Board(gameBuilder.getDimension());
        this.setBoard(board);
        this.setPlayers(gameBuilder.getPlayers());
        this.winingStrategyList = new ArrayList<>();
        for (WinningStrategyType winingStrategyType : gameBuilder.getWiningStrategyList()) {
            this.winingStrategyList
                    .add(WinningStartegyFactory.getFactory(winingStrategyType, gameBuilder.getDimension()));
        }
        this.nextPlayerIndex = 0;
        this.setState(GameState.IN_PROGRESS);
        this.moves = new ArrayList<>();

    }

    public void makeMove() throws InvalidAttributeValueException {

        // get player
        Player player = players.get(nextPlayerIndex);
        System.out.println("Now " + player.getName() + " turn:");

        // player move
        Move move = player.makeMove(this.getBoard());

        if (move == null) {
            throw new InvalidAttributeValueException("Not properly select cell");
        }

        this.moves.add(move);
        // checkWinner
        for (WinningStrategy winingStrategy : this.getWiningStrategyList()) {
            if (winingStrategy.checkWinner(move, this.getBoard().getDimension())) {

                this.setState(GameState.WIN);
                this.setWinner(player);
                break;
            }
        }

        // if not check draw
        if (this.getState() == GameState.IN_PROGRESS) {
            if (this.moves.size() == this.getBoard().getDimension() * this.getBoard().getDimension()) {
                this.setState(GameState.DRAW);
                this.setWinner(null);
            }
        }
        // update for next move
        nextPlayerIndex++;
        nextPlayerIndex = nextPlayerIndex % players.size();
    }

    public void undoLastMove() {
        if (this.getMoves().size() == 0) {
            System.out.println("There is no move for undo");
            return;
        }
        Move lastMove = this.getMoves().get(this.getMoves().size() - 1);
        Cell cell = lastMove.getCell();
        cell.setCellState(CellState.EMPTY);
        cell.setSymbol(null);
        this.setState(GameState.IN_PROGRESS);
        this.getMoves().remove(lastMove);
        this.setWinner(null);
        this.setNextPlayerIndex((nextPlayerIndex - 1 + players.size()) % players.size());
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public int getNextPlayerIndex() {
        return nextPlayerIndex;
    }

    public void displayBoard() {
        this.board.display();
    }

    public void setNextPlayerIndex(int nextPlayerIndex) {
        this.nextPlayerIndex = nextPlayerIndex;
    }

    public List<WinningStrategy> getWiningStrategyList() {
        return winingStrategyList;
    }

    public void setWiningStrategyList(List<WinningStrategy> winingStrategyList) {
        this.winingStrategyList = winingStrategyList;
    }

    public GameState getState() {
        return state;
    }

    public void setState(GameState state) {
        this.state = state;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public void setMoves(List<Move> moves) {
        this.moves = moves;
    }

    public static class GameBuilder {
        private List<Player> players;
        private int dimension;
        private List<WinningStrategyType> winingStrategyTypeList;

        public List<Player> getPlayers() {
            return players;
        }

        public GameBuilder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        public int getDimension() {
            return dimension;
        }

        public GameBuilder setDimension(int dimension) {
            this.dimension = dimension;
            return this;
        }

        public List<WinningStrategyType> getWiningStrategyList() {
            return winingStrategyTypeList;
        }

        public GameBuilder setWiningStrategyList(List<WinningStrategyType> winingStrategyTypeList) {
            this.winingStrategyTypeList = winingStrategyTypeList;
            return this;
        }

        public Game build() throws InvalidAttributeValueException {
            if (this.getPlayers().size() >= this.getDimension())
                throw new InvalidAttributeValueException("Player size should be 2 or lees than " + this.getDimension());
            if (this.getDimension() < 2)
                throw new InvalidAttributeValueException("Board size should be more than 2");
            if (this.getPlayers().size() < 2)
                throw new InvalidAttributeValueException(
                        "Playes should be at least 2 or more than 2 but not exceeding board size.");
            if (this.getWiningStrategyList().size() < 1)
                throw new InvalidAttributeValueException("At least 1 winning strategy should be needed.");

            return new Game(this);
        }
    }

}
