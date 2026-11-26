package main.java.com.validators;

import main.java.com.models.Board;
import main.java.com.models.Cell;
import main.java.com.models.CellState;

public class ValidateCell {

    public static boolean validate(Board board, int row, int col) {
        int n = board.getDimension();
        if (row >= n || col >= n) {
            return false;
        }
        Cell cell = board.getCells().get(row).get(col);
        if (cell.getCellState() == CellState.FILLED) {
            return false;
        }
        return true;
    }
}
