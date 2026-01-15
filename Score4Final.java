import java.util.Scanner;

public class Score4Final {
    static char[][] board;
    static int rows, cols;
    // Using a solid circle symbol for a "checker" look
    static char[] playerSymbols = {'●', '●', '●', '●'};
    
    // ANSI Colors for the terminal
    static final String RESET = "\u001B[0m";
    static final String[] COLORS = {"\u001B[31m", "\u001B[33m", "\u001B[36m", "\u001B[32m"}; // Red, Yellow, Cyan, Green
    static final String BOARD_FRAME = "\u001B[34m"; // Blue frame

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("       WELCOME TO SCORE 4       ");
        System.out.println("================================");
        System.out.print("Choose number of players (2-4): ");
        
        int numPlayers = input.nextInt();
        if (numPlayers < 2 || numPlayers > 4) {
            System.out.println("Invalid number of players. Exiting.");
            return;
        }

        // Dynamic board sizing based on player count
        if (numPlayers == 2) { rows = 6; cols = 7; } 
        else if (numPlayers == 3) { rows = 7; cols = 9; } 
        else { rows = 7; cols = 12; }

        board = new char[rows][cols];
        initBoard();

        int currentPlayer = 0;
        while (true) {
            clearScreen();
            printBoard();
            
            System.out.print(COLORS[currentPlayer] + "Player " + (currentPlayer + 1) + " (" + playerSymbols[currentPlayer] + ")" + RESET + ", choose a column: ");
            int col = input.nextInt();

            if (col < 0 || col >= cols) {
                continue; // Re-renders and asks again
            }
            if (!dropPiece(col, playerSymbols[currentPlayer])) {
                continue; // Column full
            }
            
            if (checkWinner(playerSymbols[currentPlayer])) {
                clearScreen();
                printBoard();
                System.out.println(COLORS[currentPlayer] + "★ PLAYER " + (currentPlayer + 1) + " WINS! ★" + RESET);
                break;
            }
            if (isBoardFull()) {
                clearScreen();
                printBoard();
                System.out.println("The game is a draw!");
                break;
            }
            currentPlayer = (currentPlayer + 1) % numPlayers;
        }
    }

    static void initBoard() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) board[i][j] = ' ';
        }
    }

    static void clearScreen() {
        // Moves cursor to top-left and clears screen
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void printBoard() {
        // Print Column Headers
        System.out.print("  ");
        for (int j = 0; j < cols; j++) {
            System.out.printf(" %d  ", j);
        }
        System.out.println();

        // Print Grid with Box-Drawing characters
        for (int i = 0; i < rows; i++) {
            System.out.print(BOARD_FRAME + " ║" + RESET);
            for (int j = 0; j < cols; j++) {
                String cell = " " + board[i][j] + " ";
                // Apply player color to the symbol
                for (int p = 0; p < 4; p++) {
                    if (board[i][j] == playerSymbols[p]) {
                        cell = COLORS[p] + " " + board[i][j] + " " + RESET;
                    }
                }
                System.out.print(cell + BOARD_FRAME + "║" + RESET);
            }
            System.out.println();
        }

        // Print Bottom of board
        System.out.print(BOARD_FRAME + " ╚");
        for (int j = 0; j < cols - 1; j++) System.out.print("═══╩");
        System.out.println("═══╝" + RESET);
    }

    static boolean dropPiece(int col, char symbol) {
        for (int i = rows - 1; i >= 0; i--) {
            if (board[i][col] == ' ') {
                board[i][col] = symbol;
                return true;
            }
        }
        return false;
    }

    static boolean checkWinner(char s) {
        // Horizontal
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols - 3; j++) {
                if (board[i][j] == s && board[i][j+1] == s && board[i][j+2] == s && board[i][j+3] == s) return true;
            }
        }
        // Vertical
        for (int i = 0; i < rows - 3; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == s && board[i+1][j] == s && board[i+2][j] == s && board[i+3][j] == s) return true;
            }
        }
        // Diagonal (Down-Right)
        for (int i = 0; i < rows - 3; i++) {
            for (int j = 0; j < cols - 3; j++) {
                if (board[i][j] == s && board[i+1][j+1] == s && board[i+2][j+2] == s && board[i+3][j+3] == s) return true;
            }
        }
        // Diagonal (Up-Right)
        for (int i = 3; i < rows; i++) {
            for (int j = 0; j < cols - 3; j++) {
                if (board[i][j] == s && board[i-1][j+1] == s && board[i-2][j+2] == s && board[i-3][j+3] == s) return true;
            }
        }
        return false;
    }

    static boolean isBoardFull() {
        for (int j = 0; j < cols; j++) {
            if (board[0][j] == ' ') return false;
        }
        return true;
    }
}