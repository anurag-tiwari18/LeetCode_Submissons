class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        int ans = 0;

        List<Integer> ls = new ArrayList<>();

        for(int i = 0 ; i< nums.length ; i++){
            int cnt = 1;
            for(int j = i+1; j < nums.length ;j++){

                if(nums[i] == nums[j]) ans = ans ^ nums[i];
            }
        }
        return ans;
    }
}