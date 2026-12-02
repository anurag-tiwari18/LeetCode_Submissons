class Solution {
    public String countAndSay(int n) {
        if(n == 1) return "1";

        String s = countAndSay(n-1);
        //Processing
        int cnt = 1;
        StringBuilder sb = new StringBuilder();
        for(int i =1 ; i< s.length() ;i++){
            if(s.charAt(i-1) == s.charAt(i)) cnt++;

            else{
                sb.append(cnt);
                sb.append(s.charAt(i-1));
                cnt = 1;
            }
        }
        sb.append(cnt);
        sb.append(s.charAt(s.length()-1));
        return sb.toString();
    }
}