package TicTacToe;
import java.util.Scanner;

public class TicTacToeGame {

    static char[][] board = new char[3][3];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Welcome to Tic-Tac-Toe Game ===");
        char playAgain;

        do {
            resetBoard();
            playGame();
            System.out.print("Do you want to play again? (y/n): ");
            playAgain = sc.next().charAt(0);
        } while (playAgain == 'y' || playAgain == 'Y');

        System.out.println("Thanks for playing!");
    }

    // Reset board with numbers 1-9
    public static void resetBoard() {
        char count = '1';
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = count++;
            }
        }
    }

    // Display the board
    public static void displayBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.print(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) {
                System.out.println("\n---|---|---");
            }
        }
        System.out.println("\n");
    }

    // Main game loop
    public static void playGame() {
        char currentPlayer = 'X';
        int moves = 0;

        while (true) {
            displayBoard();
            System.out.print("Player " + currentPlayer + ", enter your move (1-9): ");
            int move = getValidMove();

            placeMove(currentPlayer, move);
            moves++;

            if (checkWinner(currentPlayer)) {
                displayBoard();
                System.out.println("🎉 Player " + currentPlayer + " wins!");
                break;
            }

            if (moves == 9) {
                displayBoard();
                System.out.println("🤝 It's a draw!");
                break;
            }

            // Switch player
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }

    // Validate and get a correct move
    public static int getValidMove() {
        int move;
        while (true) {
            while (!sc.hasNextInt()) {
                System.out.print("Invalid input! Enter a number between 1 and 9: ");
                sc.next();
            }
            move = sc.nextInt();
            if (move >= 1 && move <= 9 && isCellEmpty(move)) {
                return move;
            } else {
                System.out.print("Invalid move! Try again: ");
            }
        }
    }

    // Check if cell is empty
    public static boolean isCellEmpty(int move) {
        int row = (move - 1) / 3;
        int col = (move - 1) % 3;
        return board[row][col] != 'X' && board[row][col] != 'O';
    }

    // Place the player's symbol
    public static void placeMove(char player, int move) {
        int row = (move - 1) / 3;
        int col = (move - 1) % 3;
        board[row][col] = player;
    }

    // Check winning condition
    public static boolean checkWinner(char player) {
        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                (board[0][i] == player && board[1][i] == player && board[2][i] == player)) {
                return true;
            }
        }
        // Check diagonals
        if ((board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
            (board[0][2] == player && board[1][1] == player && board[2][0] == player)) {
            return true;
        }
        return false;
    }
}