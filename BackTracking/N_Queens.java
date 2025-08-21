package BackTracking;

import java.util.ArrayList;
import java.util.List;

public class N_Queens {

    public void queen(char[][] board, int row, List<List<String>> ans) {
        if (row == board.length) {
            ans.add(makeString(board));
            return;
        }
        for (int i = 0; i < board.length; i++) {
            if (isSafe(board, row, i)) {
                board[row][i] = 'Q'; // Place queen
                queen(board, row + 1, ans); // Recurse for the next row
                board[row][i] = '.'; // Backtrack
            }
        }
    }

    static boolean isSafe(char[][] board, int row, int col) {
        // Check for column conflicts
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') return false;
        }

        // Check for upper-left diagonal conflicts
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') return false;
        }

        // Check for upper-right diagonal conflicts
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') return false;
        }

        return true;
    }

    private List<String> makeString(char[][] board) {
        List<String> res = new ArrayList<>();
        for (char[] row : board) {
            res.add(new String(row));
        }
        return res;
    }

    public List<List<String>> solvedNQueens(int n) {
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.'; // Initialize board with empty cells
            }
        }
        List<List<String>> ans = new ArrayList<>();
        queen(board, 0, ans); // Start the recursion from the first row
        return ans;
    }

    public static void main(String[] args) {
        N_Queens nQueens = new N_Queens();
        int n = 4; // Example for 4-Queens problem
        List<List<String>> solutions = nQueens.solvedNQueens(n);
        System.out.println("Number of solutions: " + solutions.size());
        for (List<String> solution : solutions) {
            for (String row : solution) {
                System.out.println(row);
            }
            System.out.println();
        }
    }
}
