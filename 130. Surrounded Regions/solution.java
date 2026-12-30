class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;

        // First and last column check karo
        for (int i = 0; i < m; i++) {
            dfs(board, i, 0);
            dfs(board, i, n - 1);
        }

        // First and last row check karo
        for (int j = 0; j < n; j++) {
            dfs(board, 0, j);
            dfs(board, m - 1, j);
        }

        // Remaining O ko X karo, safe O ko wapas O
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                } else if (board[i][j] == '#') {
                    board[i][j] = 'O';
                }
            }
        }
    }

    private void dfs(char[][] board, int row, int col) {
        int m = board.length;
        int n = board[0].length;

        // Boundary check + already visited check
        if (row < 0 || row >= m ||
            col < 0 || col >= n ||
            board[row][col] != 'O') {
            return;
        }

        // Border-connected O ko safe mark karo
        board[row][col] = '#';

        // Four directions mein DFS
        dfs(board, row - 1, col); // Up
        dfs(board, row + 1, col); // Down
        dfs(board, row, col - 1); // Left
        dfs(board, row, col + 1); // Right
    }
}