class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer , Integer > mpp = new HashMap<>();

        for(int i = 0 ; i < nums.length ; i++){
            mpp.put(nums[i] , i);
        }

        for(int[] op : operations){
            if(mpp.containsKey(op[0])){
                nums[mpp.get(op[0])] = op[1];
                mpp.put(op[1] , mpp.get(op[0]));
                mpp.remove(op[0]);
            }
        }
        return nums;
    }
}