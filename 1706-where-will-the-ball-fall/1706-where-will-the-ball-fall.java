class Solution {
    public int[] findBall(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[] result = new int[cols];

        for (int ball = 0; ball < cols; ball++) {
            int col = ball;

            for (int row = 0; row < rows; row++) {
                int dir = grid[row][col];       
                int nextCol = col + dir;
                if (nextCol < 0 || nextCol >= cols || grid[row][nextCol] != dir) {
                    col = -1;
                    break;
                }

                col = nextCol;
            }

            result[ball] = col;
        }

        return result;
    }
}