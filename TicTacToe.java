static boolean isValidMove(int row, int col) {

    // Check boundaries (0 to 2)
    if (row < 0 || row > 2 || col < 0 || col > 2) {
        return false;
    }

    // Check if the cell is empty
    if (board[row][col] != ' ') {
        return false;
    }

    return true; // valid move
}