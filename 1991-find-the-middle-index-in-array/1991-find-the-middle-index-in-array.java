class Solution {
    public int findMiddleIndex(int[] nums) {
        int n = nums.length;

        if( n == 1 ) return 0;
        long[] prefix = new long[n];
        prefix[0] = nums[0];
        long[] suffix = new long[n];
        suffix[n-1] = nums[n-1];

        for(int i = 1  ; i< n ; i++){
            prefix[i] = prefix[i-1] + nums[i];
        }

        for(int i = n-2 ; i>=0 ; i--){
            suffix[i] = nums[i] + suffix[i+1];
        }

        int idx = -1;

        if(suffix[1] == 0) return 0;

        for(int i = 1 ; i < n-1 ; i++){
           if(prefix[i-1] == suffix[i+1]) return i;
        }

        if(prefix[n-2] == 0) return n-1;


        return idx;        
    }
}