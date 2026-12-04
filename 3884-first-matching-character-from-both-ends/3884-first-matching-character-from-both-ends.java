class Solution {
    public int firstMatchingIndex(String s) {
        // int i=0 , j=s.length()-1;
        // while(i<=j){
        //     if(s.charAt(i) == s.charAt(j)) return i;
        //     i++;
        //     j--;
        // }

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==(s.charAt(s.length()-i-1))) return i;
        }
        return -1;
    }
}