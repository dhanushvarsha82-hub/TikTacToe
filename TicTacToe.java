public class TicTacToe {

    // Create empty board
    static char[][] board = new char[3][3];

    public static void main(String[] args) {

        // Place a move
        placeMove(0, 0, 'X');

        // Print updated cell
        System.out.println(board[0][0]);  // Output: X
    }

    // UC6: Place symbol on board
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}