class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String , Integer> mpp = new HashMap<>();
        for(String str : arr){
            mpp.put(str , mpp.getOrDefault(str,0)+1);
        }

        for(String s : arr){
            if(mpp.get(s) == 1){
                k--;
                if(k==0) return s;
            }
        }
        return "";
    }
}