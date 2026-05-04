package ticTacToeGame;

import java.util.Scanner;
import java.util.Random;

public class TicTacToeGame {

    public static void main(String[] args) {
        // UC1: Initialize the 2D Array Board
        char[][] board = new char[3][3];
        initializeBoard(board);
        
        // UC2: Toss to Decide First Player
        Random rand = new Random();
        boolean isPlayer1Turn = rand.nextInt(2) == 0;
        char player1Symbol = isPlayer1Turn ? 'X' : 'O';
        char computerSymbol = (player1Symbol == 'X') ? 'O' : 'X';
        
        boolean gameActive = true;
        System.out.println("Toss result: " + (isPlayer1Turn ? "Player 1" : "Computer") + " starts!");

        // UC8: Main Game Loop
        while (gameActive) {
            displayBoard(board);
            char currentSymbol = isPlayer1Turn ? player1Symbol : computerSymbol;
            System.out.println("\n--- " + (isPlayer1Turn ? "Player 1" : "Computer") + "'s Turn (" + currentSymbol + ") ---");

            int row, col;
            if (isPlayer1Turn) {
                // UC3, UC4, UC5: Human Move Logic[cite: 1]
                int[] move = getHumanMove(board);
                row = move[0];
                col = move[1];
            } else {
                // UC7: Computer Move Logic[cite: 1]
                int[] move = getComputerMove(board);
                row = move[0];
                col = move[1];
            }

            // UC6: Update State[cite: 1]
            board[row][col] = currentSymbol;

            // UC9: Check Win[cite: 1]
            if (checkWin(board, currentSymbol)) {
                displayBoard(board);
                System.out.println("Game Over! " + (isPlayer1Turn ? "Player 1" : "Computer") + " Wins!");
                gameActive = false;
            } 
            // UC10: Draw Detection[cite: 1]
            else if (checkDraw(board)) {
                displayBoard(board);
                System.out.println("Game Over! It's a Draw!");
                gameActive = false;
            } else {
                // UC8: Switch Turn[cite: 1]
                isPlayer1Turn = !isPlayer1Turn;
            }
        }
    }

    // UC1: Nested Loops for Initialization[cite: 1]
    public static void initializeBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    // Logic for Printing Board[cite: 1]
    public static void displayBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // UC3, UC4, UC5 Combined: Human Input and Validation[cite: 1]
    public static int[] getHumanMove(char[][] board) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter slot (1-9): ");
            int slot = sc.nextInt();
            int r = (slot - 1) / 3;
            int c = (slot - 1) % 3;

            if (r >= 0 && r < 3 && c >= 0 && c < 3 && board[r][c] == '-') {
                return new int[]{r, c};
            }
            System.out.println("Invalid move! Try an empty slot between 1-9.");
        }
    }

    // UC7: Random Computer Move[cite: 1]
    public static int[] getComputerMove(char[][] board) {
        Random rand = new Random();
        while (true) {
            int slot = rand.nextInt(9) + 1;
            int r = (slot - 1) / 3;
            int c = (slot - 1) % 3;
            if (board[r][c] == '-') return new int[]{r, c};
        }
    }

    // UC9: Pattern Matching for Win Detection[cite: 1]
    public static boolean checkWin(char[][] board, char s) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == s && board[i][1] == s && board[i][2] == s) return true; // Row check[cite: 1]
            if (board[0][i] == s && board[1][i] == s && board[2][i] == s) return true; // Col check[cite: 1]
        }
        return (board[0][0] == s && board[1][1] == s && board[2][2] == s) || // Diagonals[cite: 1]
               (board[0][2] == s && board[1][1] == s && board[2][0] == s);
    }

    // UC10: Loop Traversal for Draw Detection[cite: 1]
    public static boolean checkDraw(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') return false; // Found an empty cell[cite: 1]
            }
        }
        return true; // No empty cells remain[cite: 1]
    }
}