import java.util.Scanner;

public class MainConsole {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Player 1 name: ");
        String player1 = scanner.nextLine();
        System.out.print("Enter Player 2 name: ");
        String player2 = scanner.nextLine();

        TicTacToe game = new TicTacToe();
        boolean gameWon = false;
        String winner = "Draw";

        while (!game.isBoardFull() && !gameWon) {
            game.printBoard();
            System.out.println("Player " + game.getCurrentPlayer() + ", enter your move (row and column: 0-2): ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();
            if (game.makeMove(row, col)) {
                gameWon = game.checkForWin();
                if (!gameWon) {
                    game.changePlayer();
                }
            } else {
                System.out.println("Invalid move, try again.");
            }
        }

        game.printBoard();
        if (gameWon) {
            winner = (game.getCurrentPlayer() == 'X') ? player1 : player2;
            System.out.println(winner + " wins!");
        } else {
            System.out.println("It's a draw!");
        }

        Database.saveResult(player1, player2, winner);
    }
}
