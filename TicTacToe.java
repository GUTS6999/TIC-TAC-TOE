import java.util.Scanner;

public class TicTacToe {

    static char[][] board;
    static char currentPlayer;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        do {
            initBoard();
            currentPlayer = 'X';
            boolean isGameOver = false;

            System.out.println("\n╔══════════════════════════╗");
            System.out.println("║   🎮  TIC  TAC  TOE  🎮   ║");
            System.out.println("╚══════════════════════════╝");
            System.out.println("  Positions layout:");
            System.out.println("   1 | 2 | 3");
            System.out.println("  ---+---+---");
            System.out.println("   4 | 5 | 6");
            System.out.println("  ---+---+---");
            System.out.println("   7 | 8 | 9\n");

            while (!isGameOver) {
                printBoard();
                System.out.print("  Player " + currentPlayer + ", enter position (1-9): ");

                int position;
                // Guard against non-integer input
                if (!scanner.hasNextInt()) {
                    System.out.println("  ⚠️  Please enter a number between 1 and 9!");
                    scanner.next(); // discard bad token
                    continue;
                }
                position = scanner.nextInt();

                if (placeMark(position)) {
                    if (checkWinner()) {
                        printBoard();
                        System.out.println("  🎉 Player " + currentPlayer + " wins! Congrats!\n");
                        isGameOver = true;
                    } else if (isBoardFull()) {
                        printBoard();
                        System.out.println("  🤝 It's a draw! Well played both!\n");
                        isGameOver = true;
                    } else {
                        switchPlayer();
                    }
                } else {
                    System.out.println("  ❌ Invalid move! Cell is either taken or out of range. Try again.\n");
                }
            }

            System.out.print("  🔄 Play again? (y/n): ");
        } while (scanner.next().equalsIgnoreCase("y"));

        System.out.println("\n  Thanks for playing! 👋\n");
        scanner.close();
    }

    /** Resets the board to the initial position labels. */
    static void initBoard() {
        board = new char[][]{
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
        };
    }

    /** Pretty-prints the current board state. */
    static void printBoard() {
        System.out.println();
        System.out.println("   " + board[0][0] + " | " + board[0][1] + " | " + board[0][2]);
        System.out.println("  ---+---+---");
        System.out.println("   " + board[1][0] + " | " + board[1][1] + " | " + board[1][2]);
        System.out.println("  ---+---+---");
        System.out.println("   " + board[2][0] + " | " + board[2][1] + " | " + board[2][2]);
        System.out.println();
    }

    /**
     * Places the current player's mark on the board.
     *
     * @Nishant position 1-9 cell number
     * @return true if the move was valid and applied, false otherwise
     */
    static boolean placeMark(int position) {
        if (position < 1 || position > 9) return false;

        int row = (position - 1) / 3;
        int col = (position - 1) % 3;

        if (board[row][col] != 'X' && board[row][col] != 'O') {
            board[row][col] = currentPlayer;
            return true;
        }
        return false;
    }

    /** Switches the active player between X and O. */
    static void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    /**
     * Checks whether the current player has a winning combination.
     *
     * @return true if the current player has won
     */
    static boolean checkWinner() {
        for (int i = 0; i < 3; i++) {
            // Check rows
            if (board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer)
                return true;
            // Check columns
            if (board[0][i] == currentPlayer && board[1][i] == currentPlayer && board[2][i] == currentPlayer)
                return true;
        }
        // Check diagonals
        if (board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer)
            return true;
        if (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer)
            return true;

        return false;
    }

    /**
     * Checks if all cells have been filled.
     *
     * @return true if the board is full (no empty positions remain)
     */
    static boolean isBoardFull() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c] != 'X' && board[r][c] != 'O') return false;
            }
        }
        return true;
    }
}