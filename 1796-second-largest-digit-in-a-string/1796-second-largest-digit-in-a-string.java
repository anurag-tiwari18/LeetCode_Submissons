class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int Smax = -1;
        for(char ch : s.toCharArray()){
            if(!Character.isDigit(ch)) continue;
            int val = ch - '0';
            if(val > max){
                Smax = max;
                max = val;
            }
            if(val > Smax && val < max){
                Smax = val;
            }
        }
        return Smax;
    }
}