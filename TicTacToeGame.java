package ticTacToeGame;

public class TicTacToeGame {

    // 1. Pattern Matching & Logical Conditions
    public static boolean checkWin(char[][] board, char symbol) {
        // Check Rows and Columns using Loop-Based Checks
        for (int i = 0; i < 3; i++) {
            // Check Row i
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) {
                return true;
            }
            // Check Column i
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol) {
                return true;
            }
        }

        // Check Diagonals
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        // Example winning board for 'X'
        char[][] board = {
            {'X', 'X', 'X'},
            {'O', '-', 'O'},
            {'-', '-', '-'}
        };

        if (checkWin(board, 'X')) {
            System.out.println("Result: X has won the game!");
        }
    }
}