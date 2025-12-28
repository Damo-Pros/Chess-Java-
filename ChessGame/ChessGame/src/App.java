import java.util.Scanner;

public class App {

    static String[][] board = new String[8][8];
    static boolean whiteTurn = true;

    public static void main(String[] args) {
        setupBoard();
        Scanner input = new Scanner(System.in);

        while (true) {
            printBoard();
            System.out.print("Enter move (example: e2 e4): ");
            String move = input.nextLine();
            makeMove(move);
        }
    }

    // HERES THE SETUP BOARD
    public static void setupBoard() {
        // The black pieces
        board[0] = new String[]{"r","n","b","q","k","b","n","r"};
        for (int i = 0; i < 8; i++) board[1][i] = "p";

        // The empty squares
        for (int r = 2; r <= 5; r++)
            for (int c = 0; c < 8; c++)
                board[r][c] = ".";

        // The white pieces
        for (int i = 0; i < 8; i++) board[6][i] = "P";
        board[7] = new String[]{"R","N","B","Q","K","B","N","R"};
    }

    // PRINT BOARD
    public static void printBoard() {
        System.out.println();
        for (int r = 0; r < 8; r++) {
            System.out.print((8 - r) + " ");
            for (int c = 0; c < 8; c++)
                System.out.print(board[r][c] + " ");
            System.out.println();
        }
        System.out.println("  a b c d e f g h");
        System.out.println();
    }

    //MOVE PIECE (NO RULES YET)
    public static void makeMove(String move) {
    if (move.length() != 5) {
        System.out.println("Invalid format. Use: e2 e4");
        return;
    }

    String from = move.substring(0, 2);
    String to = move.substring(3, 5);

    int fromCol = from.charAt(0) - 'a';
    int fromRow = 8 - Character.getNumericValue(from.charAt(1));

    int toCol = to.charAt(0) - 'a';
    int toRow = 8 - Character.getNumericValue(to.charAt(1));

    String piece = board[fromRow][fromCol];

    // ----------------- VALIDATION -----------------

    // 1️⃣ Can't move nothing
    if (piece.equals(".")) {
        System.out.println("No piece there!");
        return;
    }

    // 2️⃣ Turn enforcement
    if (whiteTurn && piece.equals(piece.toLowerCase())) {
        System.out.println("It's WHITE'S turn!");
        return;
    }

    if (!whiteTurn && piece.equals(piece.toUpperCase())) {
        System.out.println("It's BLACK'S turn!");
        return;
    }

    // ----------------- MOVE -----------------
    board[fromRow][fromCol] = ".";
    board[toRow][toCol] = piece;

    // Switch turn
    whiteTurn = !whiteTurn;
}

       
    }
