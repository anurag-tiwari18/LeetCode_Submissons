class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        long max = 0;
        int sign = 1;
        //case 1
        int x = nums[n-1];
        int y = nums[n-2];
        
        long prod = (long) x * y;
        
        if(Math.abs(prod) > max){
            max = prod;
        }

        //case 2
        int a = nums[n-1];
        int b = nums[0];
        
        long prod2 = (long) a * b;
        
        if(Math.abs(prod2) > Math.abs(max)){
            max = prod2;
        }

        //
        int c = nums[0];
        int d = nums[1];
        
        long prod3 = (long) c * d;
        
        if(Math.abs(prod3) > Math.abs(max)){
            max = prod3;
        }

        return Math.abs(max) * 100000;
    }
}