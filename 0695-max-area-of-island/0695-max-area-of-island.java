class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] vis = new int[m][n];

        int max = 0;

        for(int i = 0 ; i< m ; i++){
            for(int j = 0 ; j < n ; j++){
                if(grid[i][j] == 1 &&  vis[i][j] == 0){
                   int[] area = {0};
                   DFS(grid , vis , i , j , area);

                   max = Math.max(area[0] , max);
                }
            }
        }

        return max;
        
    }
    static void DFS(int[][] grid ,int[][] vis , int r , int c , int[] area){
        vis[r][c] = 1;
        area[0] += 1;

        //4 cases
        if(r > 0 && grid[r-1][c] == 1 && vis[r-1][c] != 1)
        {
            DFS(grid , vis , r-1 , c , area);
        }
        
        if(r < grid.length-1 && grid[r+1][c] == 1 && vis[r+1][c] != 1)
        {
            DFS(grid , vis , r+1 , c , area);
        }
        
        if(c > 0 && grid[r][c-1] == 1 && vis[r][c-1] != 1)
        {
            DFS(grid , vis , r , c-1 , area);
        }
        
        if(c < grid[0].length-1 && grid[r][c+1] == 1 && vis[r][c+1] != 1)
        {
            DFS(grid , vis , r, c+1 , area);
        }

    }
}