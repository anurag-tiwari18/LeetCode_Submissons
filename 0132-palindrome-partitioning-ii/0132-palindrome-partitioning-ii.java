class Solution {
    public int minCut(String s) {
        int[][] dp = new int[s.length()][s.length()];
        for(int[] row : dp){
            Arrays.fill(row , -1);
        }
        return Solve(s, 0 , s.length()-1 , dp);
    }
    static int Solve(String s , int i , int j , int[][] dp){
        if(i >= j) return 0;

        if(dp[i][j] != -1) return dp[i][j];

        if(isPalindrome(s , i , j)) return dp[i][j] = 0;

        int ans = Integer.MAX_VALUE;
        for(int k = i ; k <= j-1 ; k++){
            if(isPalindrome(s , i , k)){
            int temp = Solve(s,k+1,j ,dp)+1;
            ans = Math.min(ans , temp);                
            }
        }
        return dp[i][j] = ans;
    }
    static boolean isPalindrome(String s , int i , int j){
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
}