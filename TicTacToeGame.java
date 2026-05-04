package ticTacToeGame;

public class TicTacToeGame {

    public static void convertSlot(int slot) {
        // 1. Zero-based Indexing
        // Human enters 1-9, but arrays start at 0. Subtract 1 to adjust.
        int adjustedSlot = slot - 1;

        // 2. Mathematical Mapping using Division and Modulo
        // Integer division by 3 gives the row index.
        int row = adjustedSlot / 3; 
        
        // Modulo 3 gives the column index.
        int col = adjustedSlot % 3; 

        // 3. Utility Output
        System.out.println("Slot " + slot + " maps to: Row " + row + ", Column " + col);
    }

    public static void main(String[] args) {
        // Testing the conversion for slot 5 (Center)
        convertSlot(5); // Should result in Row 1, Col 1
        
        // Testing the conversion for slot 9 (Bottom-Right)
        convertSlot(9); // Should result in Row 2, Col 2
    }
}