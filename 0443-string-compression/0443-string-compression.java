class Solution {
    public int compress(char[] chars) {
        int cnt = 1;
        StringBuilder sb = new StringBuilder();
        for(int i = 1 ; i< chars.length ;i++){
            if(chars[i-1] == chars[i]) cnt++;

            else{
                sb.append(chars[i-1]);
                if(cnt > 1)sb.append(cnt);
                cnt = 1;
            }
        }
        sb.append(chars[chars.length-1]);
        if(cnt > 1)sb.append(cnt);
        System.out.println(sb.toString());
        int ans = 0;
        for(int i = 0 ; i<sb.length(); i++){
            chars[i] = sb.charAt(i);
            ans = i;
        }
        return ans+1;
    }
}