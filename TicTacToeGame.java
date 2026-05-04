package ticTacToeGame;

public class TicTacToeGame {

    // 1. Validation Logic Method
    public static boolean isValidMove(char[][] board, int row, int col) {
        // 2. Boundary Checking
        // Ensures the generated indices are within the 0-2 range.
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Error: Move is out of bounds!");
            return false;
        }

        // 3. Defensive Programming (Cell Occupancy Check)
        // Ensures the cell is still the empty placeholder '-'.
        if (board[row][col] != '-') {
            System.out.println("Error: This cell is already occupied!");
            return false;
        }

        // Move is both in bounds and cell is empty
        return true;
    }

    public static void main(String[] args) {
        // Example setup from UC1
        char[][] board = {{'-', 'X', '-'}, {'-', '-', '-'}, {'-', '-', '-'}};

        // Testing an invalid move (already occupied by 'X' at 0, 1)
        boolean check1 = isValidMove(board, 0, 1);
        System.out.println("Is move to (0,1) valid? " + check1);

        // Testing a valid move (empty cell at 1, 1)
        boolean check2 = isValidMove(board, 1, 1);
        System.out.println("Is move to (1,1) valid? " + check2);
    }
}