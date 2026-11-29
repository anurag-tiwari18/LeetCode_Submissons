class Solution {
    public int maxNumberOfBalloons(String text) {
        HashMap<Character , Integer > mpp = new HashMap<>();
        for(char ch : text.toCharArray()){
            mpp.put(ch , mpp.getOrDefault(ch,0)+1);
        }

        int ans = Integer.MAX_VALUE;
        String str = "balloon";

        HashMap<Character , Integer > mpp2 = new HashMap<>();

        for(char ch : str.toCharArray()){
            mpp2.put(ch , mpp2.getOrDefault(ch,0)+1);
        }

        for(char key : mpp2.keySet()){
            if(mpp.containsKey(key))ans = Math.min(ans ,mpp.get(key)/mpp2.get(key));

            else return 0;
        }
        return ans;
    }
}