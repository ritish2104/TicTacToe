package ticTacToeGame;


	import java.util.Random;

	public class TicTacToeGame {
	    public static void main(String[] args) {
	        // Game State Variables to track symbols and current player
	        char player1Symbol, player2Symbol;
	        String currentPlayer;

	        // 1. Random Number Generation
	        // Using Random class to simulate a coin toss (0 or 1)
	        Random rand = new Random();
	        int toss = rand.nextInt(2); 

	        // 2. Conditional Logic
	        // Deciding which player starts and assigning symbols
	        if (toss == 0) {
	            currentPlayer = "Player 1";
	            player1Symbol = 'X';
	            player2Symbol = 'O';
	            System.out.println("Toss Result: 0 (Player 1 won the toss)");
	        } else {
	            currentPlayer = "Player 2";
	            player1Symbol = 'O';
	            player2Symbol = 'X';
	            System.out.println("Toss Result: 1 (Player 2 won the toss)");
	        }

	        // 3. Storing and Displaying the Result
	        System.out.println(currentPlayer + " starts first with symbol: " + 
	                          (toss == 0 ? player1Symbol : player2Symbol));
	        System.out.println("Player 1 Symbol: " + player1Symbol);
	        System.out.println("Player 2 Symbol: " + player2Symbol);
	    }
	}
