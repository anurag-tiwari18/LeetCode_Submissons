class Solution {
    public int countBattleships(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        int[][] vis = new int[m][n];

        int cnt = 0;

        for(int i = 0 ; i< m ; i++){
            for(int j = 0 ; j < n ; j++){
                if(board[i][j] == 'X' && vis[i][j] != 1){
                    DFS(board , i , j , vis);
                    cnt++;
                }
            }
        }
        return cnt;
    }
    static void DFS(char[][] board , int r , int c , int[][] vis){
        int[] cell = {r ,c};
        Queue<int[]> q = new ArrayDeque<>();
        q.add(cell);
        vis[r][c] = 1;

        //2 Cases
        if( r < board.length-1 && board[r+1][c] == 'X' && vis[r+1][c] != 1)
        DFS(board , r+1 , c , vis);

        if(c < board[0].length-1 && board[r][c+1] == 'X' && vis[r][c+1] != 1)
        DFS(board , r, c+1 , vis);
    }
}