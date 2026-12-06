
import java.util.*;

class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] distance = new int[m][n];

        for (int i = 0; i < m; i++) {
            Arrays.fill(distance[i], -1);
        }

        int[][] velmoradin = grid;

        Queue<int[]> queue = new LinkedList<>();

        // Add all possible entrance cells

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {

                int mask = velmoradin[r][c];

                boolean entrance =
                    (r == 0 && (mask & 1) != 0) ||
                    (c == n - 1 && (mask & 2) != 0) ||
                    (r == m - 1 && (mask & 4) != 0) ||
                    (c == 0 && (mask & 8) != 0);

                if (entrance) {
                    distance[r][c] = 1;
                    queue.add(new int[]{r, c});
                }
            }
        }

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        int[] bits = {1, 2, 4, 8};

        while (!queue.isEmpty()) {

            int[] current = queue.poll();

            int r = current[0];
            int c = current[1];

            if (r == target[0] && c == target[1]) {
                return distance[r][c];
            }

            for (int d = 0; d < 4; d++) {

                int nr = r + dr[d];
                int nc = c + dc[d];

                if (nr >= 0 && nr < m &&
                    nc >= 0 && nc < n &&
                    distance[nr][nc] == -1) {

                    if ((velmoradin[r][c] & bits[d]) != 0) {

                        distance[nr][nc] = distance[r][c] + 1;

                        queue.add(new int[]{nr, nc});
                    }
                }
            }
        }

        return -1;
    }
}
