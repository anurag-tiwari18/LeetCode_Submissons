class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String , Integer > mpp1 = new HashMap<>();
        HashMap<String , Integer > mpp2 = new HashMap<>();

        for(String str : words1){
            mpp1.put(str , mpp1.getOrDefault(str,0)+1);
        }
        for(String str : words2){
            mpp2.put(str , mpp2.getOrDefault(str,0)+1);
        }

        int cnt = 0;
        for(String str : words1){
            if(mpp1.containsKey(str) && mpp2.containsKey(str) &&mpp1.get(str) == 1 && mpp2.get(str) == 1) cnt++;
        }
        return cnt;
    }
}