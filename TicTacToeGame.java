package ticTacToeGame;

import java.util.Scanner;

public class TicTacToeGame {
    
    // 1. Method Creation & Separation of Concerns
    // This method handles ONLY the input logic
    public static int getPlayerInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a slot number (1-9): ");
        
        // 2. User Input Handling
        int slot = sc.nextInt();
        
        // 3. Return the slot value to the game logic
        return slot;
    }

    public static void main(String[] args) {
        // Calling the method and storing the result
        int selectedSlot = getPlayerInput();
        System.out.println("You selected slot: " + selectedSlot);
    }
}