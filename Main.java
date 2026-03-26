
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        game.play();
    }
}

class TicTacToe {

    private final char[][] board = new char[3][3];
    private char currentPlayer;
    private final Scanner scanner = new Scanner(System.in);

    public TicTacToe() {
        resetBoard();
        currentPlayer = 'X';
    }

    private void resetBoard() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = ' ';
            }
        }
    }

    private void printBoard() {
        System.out.println("\n  0 1 2");
        for (int r = 0; r < 3; r++) {
            System.out.print(r + " ");
            for (int c = 0; c < 3; c++) {
                System.out.print(board[r][c]);
                if (c < 2) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (r < 2) {
                System.out.println("  -----");
            }
        }
    }

    private boolean move(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Invalid move. Row and column must be between 0 and 2.");
            return false;
        }
        if (board[row][col] != ' ') {
            System.out.println("Cell already occupied. Pick another.");
            return false;
        }
        board[row][col] = currentPlayer;
        return true;
    }

    private boolean checkWin() {
        // rows and cols
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) {
                return true;
            }
            if (board[0][i] == currentPlayer && board[1][i] == currentPlayer && board[2][i] == currentPlayer) {
                return true;
            }
        }
        // diagonals
        if (board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) {
            return true;
        }
        if (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer) {
            return true;
        }
        return false;
    }

    private boolean boardFull() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    private void togglePlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    public void play() {
        System.out.println("Welcome to Tic Tac Toe!");
        boolean playAgain = true;

        while (playAgain) {
            resetBoard();
            currentPlayer = 'X';
            boolean gameEnded = false;

            while (!gameEnded) {
                printBoard();
                System.out.println("Player " + currentPlayer + ", enter row and column (e.g. 1 2):");
                int row, col;
                try {
                    row = scanner.nextInt();
                    col = scanner.nextInt();
                } catch (Exception e) {
                    System.out.println("Input error. Please enter two integers.");
                    scanner.nextLine(); // discard invalid input
                    continue;
                }

                if (!move(row, col)) {
                    continue;
                }

                if (checkWin()) {
                    printBoard();
                    System.out.println("Player " + currentPlayer + " wins!");
                    gameEnded = true;
                } else if (boardFull()) {
                    printBoard();
                    System.out.println("It's a draw!");
                    gameEnded = true;
                } else {
                    togglePlayer();
                }
            }

            System.out.println("Play again? (y/n)");
            String answer = scanner.next().trim().toLowerCase();
            playAgain = answer.equals("y") || answer.equals("yes");
        }

        System.out.println("Thanks for playing!");
        System.out.println("ciao");
    }
}
