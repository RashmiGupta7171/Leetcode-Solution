class Solution {
  public char[][] updateBoard(char[][] board, int[] click) {

        int row = click[0];
        int col = click[1];

        if (board[row][col] == 'M') {
            board[row][col] = 'X';
            return board;
        }

        dfs(board, row, col);

        return board;
    }

    private void dfs(char[][] board, int row, int col) {

        int m = board.length;
        int n = board[0].length;

        int[][] directions = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
        };

        int mines = 0;

        for (int[] dir : directions) {
            int newRow = row + dir[0];
            int newCol = col + dir[1];

            if (newRow >= 0 && newRow < m &&
                newCol >= 0 && newCol < n &&
                board[newRow][newCol] == 'M') {

                mines++;
            }
        }

        if (mines > 0) {
            board[row][col] = (char) ('0' + mines);
            return;
        }

        board[row][col] = 'B';

        for (int[] dir : directions) {
            int newRow = row + dir[0];
            int newCol = col + dir[1];

            if (newRow >= 0 && newRow < m &&
                newCol >= 0 && newCol < n &&
                board[newRow][newCol] == 'E') {

                dfs(board, newRow, newCol);
            }
        }
    }
}
