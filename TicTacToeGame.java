package ticTacToeGame;

public class TicTacToeGame {
	    public static void main(String[] args) {
	        // 1. 2D Array (Board Representation)
	        // Creates a table with 3 rows and 3 columns
	        char[][] board = new char[3][3];

	        // 2. Initialization Logic
	        // Filling each cell with a placeholder symbol '-'
	        for (int i = 0; i < 3; i++) {       // Outer loop handles rows
	            for (int j = 0; j < 3; j++) {   // Inner loop handles columns
	                board[i][j] = '-';          // Indicates the cell is not yet occupied
	            }
	        }

	        // 3. Console Output Formatting
	        // Printing the board in a readable format
	        System.out.println("Empty Tic-Tac-Toe Board:");
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                System.out.print(board[i][j] + " "); // Proper spacing for clarity
	            }
	            System.out.println(); // Moves to the next row[cite: 1]
	        }
	    }
}
