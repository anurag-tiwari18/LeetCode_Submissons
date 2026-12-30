class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String[] words1 = s1.split(" ");
        String[] words2 = s2.split(" ");
        // HashMap<String , Integer > mpp1 = new HashMap<>();
        // HashMap<String , Integer > mpp2 = new HashMap<>();        

        // for (String str : words1) {
        //     mpp1.put(str, mpp1.getOrDefault(str, 0) + 1);
        // }
        // for (String str : words2) {
        //     mpp2.put(str, mpp2.getOrDefault(str, 0) + 1);
        // }

        // better way
        HashMap<String , Integer > mpp = new HashMap<>();        
        List<String> ls = new ArrayList<>();
        for (String str : words1) {
            mpp.put(str, mpp.getOrDefault(str, 0) + 1);
        }
        for (String str : words2) {
            mpp.put(str, mpp.getOrDefault(str, 0) + 1);
        }

        for(String str : mpp.keySet()){
            if(mpp.get(str) == 1) ls.add(str);
        }
        

        String[] ans = new String[ls.size()];

        // for(int i = 0 ;i < ls.size() ;i++){
        //     ans[i] = ls.get(i);
        // }
        ls.toArray(ans);

        return ans;
    }
}