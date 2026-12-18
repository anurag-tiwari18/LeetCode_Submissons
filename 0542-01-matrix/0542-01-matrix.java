class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length, n = mat[0].length;

        int[][] dist = new int[m][n];

        int[][] dir = {
            {-1, 0},
            {0, 1},
            {1, 0},
            {0, -1}
        };

        Queue<int[]> q = new ArrayDeque<>();

        // Add all zero cells to the queue
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0) {
                    q.offer(new int[]{i, j});
                    dist[i][j] = 0;
                } else {
                    dist[i][j] = -1;
                }
            }
        }

        // Multi-source BFS
        while (!q.isEmpty()) {
            int[] cell = q.poll();

            for (int k = 0; k < 4; k++) {
                int nr = cell[0] + dir[k][0];
                int nc = cell[1] + dir[k][1];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n || dist[nr][nc] != -1)
                    continue;

                dist[nr][nc] = dist[cell[0]][cell[1]] + 1;

                q.offer(new int[]{nr, nc});
            }
        }

        return dist;
    }
}

