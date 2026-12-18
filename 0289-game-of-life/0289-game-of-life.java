
class Solution {
    public void gameOfLife(int[][] board) {

        int rows = board.length;
        int cols = board[0].length;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                int nei = 0;

                for (int i = r - 1; i <= r + 1; i++) {
                    for (int j = c - 1; j <= c + 1; j++) {
                        if ((i == r && j == c) ||
                            i < 0 || j < 0 ||
                            i >= rows || j >= cols) {
                            continue;
                        }
                        if (board[i][j] == 1 || board[i][j] == 3) {
                            nei++;
                        }
                    }
                }
                if (board[r][c] == 1) {
                    if (nei == 2 || nei == 3) {
                        board[r][c] = 3;
                    }
                }
                else if (nei == 3) {
                    board[r][c] = 2;
                }
            }
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                if (board[r][c] == 1) {
                    board[r][c] = 0;
                }
                else if (board[r][c] == 2 || board[r][c] == 3) {
                    board[r][c] = 1;
                }
            }
        }
    }
}
