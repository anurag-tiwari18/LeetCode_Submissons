class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new ArrayDeque<>();
        for(int i = 0 ; i < grid.length ; i++){
            for(int j = 0 ; j < grid[0].length ; j++){
                if(grid[i][j] == 2) q.add(new int[]{i , j , 0});
            }
        }

        int t = 0;

        while(!q.isEmpty()){
            int[] rotten = q.poll();
            int i = rotten[0];
            int j = rotten[1];
            t = Math.max(rotten[2] , t);

            if(i > 0 && grid[i-1][j] == 1){
                q.add(new int[]{i-1 , j , rotten[2]+1});
                grid[i-1][j] = 2;
            }
            if(j > 0 && grid[i][j-1] == 1){
                q.add(new int[]{i , j-1 , rotten[2]+1});
                grid[i][j-1] = 2;
            }
            if(i < grid.length-1 && grid[i+1][j] == 1){
                q.add(new int[]{i+1 , j , rotten[2]+1});
                grid[i+1][j] = 2;
            }
            if(j < grid[0].length-1 && grid[i][j+1] == 1){
                q.add(new int[]{i , j+1 , rotten[2]+1});
                grid[i][j+1] = 2;
            }
        }

        for(int i = 0 ; i < grid.length ; i++){
            for(int j = 0 ; j < grid[0].length ; j++){
                if(grid[i][j] == 1) return -1;
            }
        }

        return t;        
    }
}