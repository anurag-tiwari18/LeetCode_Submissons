class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if(grid[0][0] != 0 || grid[m-1][n-1] != 0) return -1;

        int[][] vis = new int[m][n];

        // DFS(grid , 0 , 0 , vis);

        Queue<int[]> q = new ArrayDeque<>();

        q.add(new int[]{0 , 0 , 1});
        vis[0][0] = 1;
        int path = 0;

        while(!q.isEmpty()){
            int[] front = q.poll();

            int i = front[0];
            int j = front[1];

            int dis = front[2];

            for(int x = -1 ; x <= 1 ; x++){
                for(int y = -1 ; y <= 1 ;y++){
                    if( x == 0 && y == 0 ) continue;

                    if(isValid(i + x , j + y , grid ,vis)){
                        vis[i+x][j+y] = 1;
                        q.add(new int[]{i+x , j+y , dis+1});
                    }
                }
            }
            if(i == m-1 && j == n-1) return dis;;
        }
        return -1;
    }
    static boolean isValid(int r , int c , int[][] grid , int[][] vis){
        if(r >= 0 && r < grid.length){
            if(c >= 0 && c < grid[0].length){
                if(grid[r][c] == 0 && vis[r][c] != 1) return true;
            }
        }
        return false;
    }
}










































    // static int DFS(int[][] grid , int r , int c , int[][] vis){
    //     boolean path = false;

    //     vis[i][j] = 1;

    //     // 8 cases
    //     int left = Math.MAX_VALUE;
    //     if(r > 0 && grid[r-1][c] == 1 && vis[r-1][c] != 1)
    //     {
    //         left  = 1 + DFS(grid , vis , r-1 , c , area);
    //     }
        

    //     int right = Math.MAX_VALUE;
    //     if(r < grid.length-1 && grid[r+1][c] == 1 && vis[r+1][c] != 1)
    //     {
    //         right = 1 + DFS(grid , vis , r+1 , c , area);
    //     }
        
    //     int top = Math.MAX_VALUE;
    //     if(c > 0 && grid[r][c-1] == 1 && vis[r][c-1] != 1)
    //     {
    //         top = 1+DFS(grid , vis , r , c-1 , area);
    //     }
        
    //     int bottom = Math.MAX_VALUE;
    //     if(c < grid[0].length-1 && grid[r][c+1] == 1 && vis[r][c+1] != 1)
    //     {
    //         bottom = 1 + DFS(grid , vis , r, c+1 , area);
    //     }

    //     int dl         
    // }