class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] prefix = new long[nums.length];

        long[] suffix = new long[nums.length];

        prefix[0] = nums[0];

        suffix[nums.length-1] = nums[nums.length-1];

        for(int i = 1 ; i< nums.length ; i++){
            prefix[i] = prefix[i-1] + nums[i];
        }

        for(int i = nums.length - 2; i>= 0 ; i--){
            suffix[i] = suffix[i+1] + nums[i];
        }


        long mindiff = Integer.MAX_VALUE;
        int ans = 0;


        for(int i = 0 ; i< nums.length; i++){

            long  leftAvg = prefix[i] / (i+1);

            long rightAvg = 0;

            if(i < nums.length -1){
                rightAvg = suffix[i+1] / (nums.length - 1 - i);
            }

            long diff = Math.abs(leftAvg - rightAvg);
            
            if( mindiff > diff){
                mindiff = diff;
                ans= i;
            }

        }

        return ans;
    }
}