class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] in = new int[n+1]; // 1 based indexiing hai isliye
        int[] out = new int[n+1]; // 1 based indexiing hai isliye

        for(int i = 0 ; i<trust.length;i++){
            int u = trust[i][0];
            int v = trust[i][1];

            out[u]++;
            in[v]++;
        }

        for(int i = 1 ; i <= n;i++){
            if(in[i] == n-1 && out[i] == 0) return i;
        }

        return -1;
    }
}