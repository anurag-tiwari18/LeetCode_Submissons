class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length();

        int n = sub.length();

        HashMap< Character , HashSet<Character> > mpp = new HashMap<>();

        for(int i = 0; i < mappings.length ; i++){
            if(!mpp.containsKey(mappings[i][0])){
                mpp.put(mappings[i][0] , new HashSet());
            }
            mpp.get(mappings[i][0]).add(mappings[i][1]);
        }

        for(int i = 0 ; i <= m-n ; i++){
            boolean found = true;
        for(int j = 0 ; j < n ; j++){
            char ch1 = s.charAt(i+j);
            char ch2 = sub.charAt(j);

            if( ch1 != ch2 ){
                if(!mpp.containsKey(ch2) || !mpp.get(ch2).contains(ch1)){
                found = false;
                break;                    
                }
            }
        }
        if(found) return found;
        }

        return false;
    }
}