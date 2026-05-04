package ticTacToeGame;

public class TicTacToeGame {

    // 1. State Update Method
    // This reusable method updates the board state based on indices
    public static void updateBoard(char[][] board, int row, int col, char symbol) {
        // 2. Array Indexing
        // Assigning the symbol ('X' or 'O') to the target position
        board[row][col] = symbol;
        
        System.out.println("Board updated: " + symbol + " placed at (" + row + "," + col + ")");
    }

    public static void main(String[] args) {
        // Initialize an empty board
        char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
        };

        // Assume UC4/UC5 provided valid coordinates (1, 1) and symbol 'X'
        updateBoard(board, 1, 1, 'X');

        // Displaying the updated state
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}