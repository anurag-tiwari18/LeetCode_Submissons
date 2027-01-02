class Solution {
    public List<String> removeAnagrams(String[] words) {
        List<String> ans = new ArrayList<>();
        List<String> word = new ArrayList<>();
        for(int i = 0 ; i < words.length ; i++){
            word.add(words[i]);
        }
        int i = 1;
        while(i < word.size()){
            if(isAnagram(word.get(i-1) , word.get(i))){
                // if(!ans.contains(word.get(i-1)))ans.add(word.get(i-1));
                word.remove(i);
            }
            else i++;
        }

        // return ans;
        return word;
        
    }
    static boolean isAnagram(String s1 , String s2){
        HashMap<Character ,Integer> mpp1 = new HashMap<>();
        HashMap<Character ,Integer> mpp2 = new HashMap<>();

        for(int i = 0 ; i < s1.length() ; i++){
            mpp1.put(s1.charAt(i) , mpp1.getOrDefault(s1.charAt(i) , 0)+1);
        }

        for(int i = 0 ; i < s2.length() ; i++){
            mpp2.put(s2.charAt(i) , mpp2.getOrDefault(s2.charAt(i) , 0)+1);
        }

        if(mpp1.size() != mpp2.size()) return false;

        for(int i = 0 ; i < s1.length() ; i++){
            if(!mpp2.containsKey(s1.charAt(i)) ||mpp1.get(s1.charAt(i)) != mpp2.get(s1.charAt(i))) return false;
        }
        return true;
    }
}