public class AllpossiblePairNQueens {

    // Solve N-Queens
    public static void nQueens(char board[][], int row) {
        // base case: if all queens placed
        if (row == board.length) {
            printBoard(board);

            count ++;
            return;
        }

        // try placing queen in each column
        for (int j = 0; j < board.length; j++) {
            if (isSafe(board, row, j)) {
                board[row][j] = 'Q';        // place queen
                nQueens(board, row + 1);    // recursive call
                board[row][j] = 'x';// backtrack
            }
        }
    }

    // check if it's safe to place queen at board[row][col]
    public static boolean isSafe(char board[][], int row, int col) {
        // check vertical column
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') return false;
        }

        // check upper-left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') return false;
        }

        // check upper-right diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') return false;
        }

        return true; // safe to place queen
    }

    // print board
    public static void printBoard(char board[][]) {
        System.out.println("--------- chess Board ------------------");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
      static int count =0;
    public static void main(String[] args) {
        int n = 4; // change to 4, 8 etc.
        char board[][] = new char[n][n];

        // initialize board with 'x'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = 'x';
            }

        }

        nQueens(board, 0);
        System.out.println("Total no of ways to print the N queens are "+ count);
    }
}
