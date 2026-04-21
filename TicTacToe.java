public class TicTacToe {

    // UC1 — initialise the 3×3 board with '-' in every cell
    static char[][] initBoard() {
        char[][] board = new char[3][3];
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';   // empty cell marker
            }
        }
        return board;
    }

    // UC1 — print the board to the console
    static void displayBoard(char[][] board) {
        System.out.println("\n  Tic-Tac-Toe\n");
        for (int row = 0; row < 3; row++) {
            System.out.print("  ");
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col]);
                if (col < 2) System.out.print(" | "); // column separator
            }
            System.out.println();
            if (row < 2) System.out.println("  ---------"); // row separator
        }
        System.out.println();
    }

    public static void main(String[] args) {
        char[][] board = initBoard();   // step 1: initialise
        displayBoard(board);            // step 2: print
    }
}