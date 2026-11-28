class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
       int n = items.length;

       int[] copies = new int[n];

       for(int i = 0 ; i< n ; i++){
        int copy = 0;
        for(int j =0 ; j < n ;j++){
            if( i != j && items[j][0] % items[i][0] == 0) copy++;
        }
        copies[i] = copy;
       }
       int[][][] dp = new int[n+1][budget+1][2];
       for(int[][] arr : dp){
        for(int[] row : arr){
            Arrays.fill(row , -1);
        }
       }
       return Solve(items , budget , copies , 0 , 1 ,dp);

    }
    static int Solve(int[][] items , int budget , int[] copies , int idx , int taken ,int[][][] dp){
        //base case
        if(budget == 0 || idx == items.length) return 0;

        if(dp[idx][budget][taken] != -1) return dp[idx][budget][taken];
        int take = 0;
        if(budget >= items[idx][1]){
            take = 1+Solve(items , budget-items[idx][1] , copies , idx , 0 ,dp);

            if(taken == 1) take +=copies[idx];
        }

        int Nottake = Solve(items , budget , copies , idx+1 , 1 , dp);

        return dp[idx][budget][taken] = Math.max(take , Nottake);
    }
}