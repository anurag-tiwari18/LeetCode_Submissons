class Solution {
    public long minSum(int[] nums1, int[] nums2) {
        long s1 = 0;
        long z1 = 0;

        for(int i = 0 ; i< nums1.length ; i++){
            s1+= nums1[i];
            if(nums1[i] == 0) z1++;
        }
        long s2 = 0;
        long z2 = 0;

        for(int i = 0 ; i< nums2.length ; i++){
            s2+= nums2[i];
            if(nums2[i] == 0) z2++;
        }

        // long ans = 0;

        // if(s1 > s2){
        //     ans = s1+z1;
        //     long diff = ans - s2;

        //     if(z2 == 0 || diff < z2) return -1;
        // }
        // else if(s2 > s1){
        //     ans = s2 + z2;
        //     long diff = ans - s1;

        //     if(z1 == 0 || diff < z1) return -1;
        // }

        // else {
        //     if(z1 > z2){
        //     ans = s1+z1;
        //     long diff = ans - s2;

        //     if(z2 == 0 || diff < z2) return -1;
        //     }

        //     else {
        //     ans = s2 + z2;
        //     long diff = ans - s1;

        //     if(z1 == 0 || diff < z1) return -1;                
        //     }
        // }

        // return ans;


        long min1 = s1 + z1;

        long min2 = s2 + z2;

        if(min1 > min2 && z2 == 0) return -1;
        if(min1 < min2 && z1 == 0) return -1;
        
        return Math.max(min1 , min2);
    }
}