class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];

        int cnt = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1' && visited[i][j] != true) {
                    cnt++;
                    BFS(grid, i, j, visited);
                }
                else{
                    visited[i][j] = true;
                }
            }
        }
        return cnt;
    }
    static void BFS(char[][] grid , int r , int c , boolean[][] visited){
        int[] cell = {r,c};

        Queue<int[]> q = new ArrayDeque<>();
        
        q.add(cell);
        visited[r][c] = true;

        while(!q.isEmpty()){
            int[] currCell = q.poll();
            
            int currR = currCell[0];
            int currC = currCell[1];

            //4 Cases

            if(currR > 0 && grid[currR-1][currC] == '1' &&  visited[currR-1][currC] != true){
                int[] cells = {currR-1 , currC};
                q.add(cells);
                visited[currR-1][currC] = true;
            } 

            if(currR < grid.length-1 && grid[currR+1][currC] == '1' &&  visited[currR+1][currC] != true){
                int[] cells = {currR+1 , currC};
                q.add(cells);
                visited[currR+1][currC] = true;
            } 

            if(currC > 0 && grid[currR][currC-1] == '1' &&  visited[currR][currC-1] != true){
                int[] cells = {currR , currC-1};
                q.add(cells);
                visited[currR][currC-1] = true;
            } 

            if(currC < grid[0].length-1 && grid[currR][currC+1] == '1' &&  visited[currR][currC+1] != true){
                int[] cells = {currR , currC+1};
                q.add(cells);
                visited[currR][currC+1] = true;
            } 
        }
    }

}