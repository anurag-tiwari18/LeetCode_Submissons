class Solution {
    public int minimumBuckets(String hamsters) {
        int i = 0;
        int cnt = 0;
        
        while(i < hamsters.length()){
            if(hamsters.charAt(i) == 'H'){
                if(i < hamsters.length()-1 && hamsters.charAt(i+1) == '.'){
                    cnt++;
                    i+=3;
                }
                else if(i > 0 && hamsters.charAt(i-1) =='.'){
                    cnt++;
                    i++;
                }
                else return -1;
            }
            else i++;
        }
        return cnt;
    }
}