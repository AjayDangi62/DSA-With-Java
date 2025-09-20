public class AllPPossiblePair {
    public static void nQueens(char board[][], int row) {
        // base case: if we filled all rows
        if (row == board.length) {
            printBoard(board);
            return;
        }

        // try placing a queen in each column (no checking)
        for (int j = 0; j < board.length; j++) {
            board[row][j] = 'Q';          // place queen
            nQueens(board, row + 1);      // recursive call
            board[row][j] = 'x';          // backtrack (undo)
        }
    }

    public static void printBoard(char board[][]) {
        System.out.println("--------- chess Board ------------------");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 2; // you can try n = 2, 3, 4...
        char board[][] = new char[n][n];

        // initialize with 'x'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = 'x';
            }
        }

        nQueens(board, 0);
    }
}
