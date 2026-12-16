class Solution {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        Queue<Integer> queue=new LinkedList<>();
        boolean[] visited=new boolean[n * n + 1];
        queue.add(1);
        visited[1]=true;
        int moves = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int curr = queue.poll();
                for (int dice = 1; dice <=6; dice++) {
                    int next = curr + dice;
                    if (next > n * n) {
                        break;
                    }

                    int r = (next - 1) / n;
                    int c = (next - 1) % n;
                    int row = n - 1 - r;

                    if (r % 2 == 1) {
                        c = n - 1 - c;

                    }

                    if (board[row][c] != -1) {
                        next = board[row][c];

                    }


                    if (next == n * n) 
                    {
                        return moves + 1;
                    }

                    if (!visited[next]) {
                        visited[next] = true;
                        queue.add(next);
                  
                  
      }
                }
            }

            moves++;
        }
   return -1;
    }
}