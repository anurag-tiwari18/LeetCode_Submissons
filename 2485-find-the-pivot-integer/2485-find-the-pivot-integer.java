class Solution {
    public int pivotInteger(int n) {
        int total_sum = n*(n+1)/2;
        for(int i = 1; i <= n ; i++){
            int prefix = i*(i+1) / 2;

            int suffix = total_sum - prefix + i;

            if(suffix == prefix) return i;
        }
        return -1;
    }
}