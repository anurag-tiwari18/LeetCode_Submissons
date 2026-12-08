class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        int sum = 0 ;
        for( int el : arr){
            sum += el;
        }
        if(sum % 3 != 0) return false;
        

        int target = sum / 3;


        int curr = 0;

        int i = 0;
        int cnt = 0;

        while(i < arr.length){

            curr += arr[i];

            if(curr == target){
                cnt++;
                if(cnt == 3) return true;
                curr = 0;
            }
            i++;
        }

        return false;
    }
}