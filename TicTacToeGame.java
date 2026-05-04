package ticTacToeGame;

public class TicTacToeGame {

    public static void main(String[] args) {
        // 1. Game State Flags
        boolean gameActive = true;
        String currentPlayer = "Player 1"; // Tracks whose turn it is
        char currentSymbol = 'X';
        int movesMade = 0;

        // 2. While Loop: The Game Engine
        // Continues until a win or draw is detected
        while (gameActive) {
            System.out.println("\n--- " + currentPlayer + "'s Turn (" + currentSymbol + ") ---");
            
            /* 
               Logic flow from previous UCs:
               1. Get Input (UC3)
               2. Convert to Index (UC4)
               3. Validate (UC5)
               4. Update Board (UC6)
            */
            
            movesMade++; // Increment move counter

            // 3. Stop logic: Check for Win or Draw
            // For now, we simulate a stop after 9 moves (Draw condition)
            if (movesMade == 9) {
                System.out.println("Game Over: It's a Draw!");
                gameActive = false;
            } else {
                // 4. Turn Switching
                // Toggles between Player 1 and Player 2/Computer
                if (currentPlayer.equals("Player 1")) {
                    currentPlayer = "Computer";
                    currentSymbol = 'O';
                } else {
                    currentPlayer = "Player 1";
                    currentSymbol = 'X';
                }
            }
        }
    }
}