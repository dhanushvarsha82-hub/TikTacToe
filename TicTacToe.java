public class TicTacToe {

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    public static void main(String[] args) {
        
        // Continuous loop until win or draw
        while (!gameOver) {
            
            if (isHumanTurn) {
                humanMove(); // Executes human logic
            } else {
                computerMove(); // Executes computer logic (UC7)
            }

            // Check if the last move ended the game
            if (checkWin() || checkDraw()) {
                gameOver = true;
                System.out.println("The game has ended!");
            } else {
                // Switch turn: true becomes false, false becomes true
                isHumanTurn = !isHumanTurn;
            }
        }
    }
}
