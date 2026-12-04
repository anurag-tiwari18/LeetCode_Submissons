class Solution {
    public String removeDigit(String number, char digit) {
        String ans = "";
        for(int i = 0 ;i < number.length() ; i++){
            if(number.charAt(i) == digit){
                StringBuilder sb = new StringBuilder();
                sb.append(number.substring(0,i));
                sb.append(number.substring(i+1));

                String curr = sb.toString();

                if(ans.isEmpty() || curr.compareTo(ans) > 0) {
                    ans = curr;
                }
            }
        }
        return ans;
    }
}