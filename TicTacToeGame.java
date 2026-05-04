package ticTacToeGame;

import java.util.Random;

public class TicTacToeGame {

    public static void computerMove(char[][] board, char symbol) {
        Random rand = new Random();
        int row, col, slot;
        boolean placed = false;

        // 1. Loop Until Valid
        // The computer keeps guessing until it finds an empty cell
        do {
            // 2. Random Generation
            // Generates a slot between 1 and 9
            slot = rand.nextInt(9) + 1;

            // 3. Logic Reuse (Calling UC4 Mapping)
            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

            // 4. Logic Reuse (Calling UC5 Validation)
            if (board[row][col] == '-') {
                // 5. Logic Reuse (Calling UC6 Update)
                board[row][col] = symbol;
                placed = true;
                System.out.println("Computer placed " + symbol + " in slot " + slot);
            }
        } while (!placed); 
    }

    public static void main(String[] args) {
        char[][] board = {
            {'X', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
        };
        
        // Simulate Computer's turn with symbol 'O'
        computerMove(board, 'O');
    }
}