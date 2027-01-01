class Solution {
    public List<String> stringSequence(String target) {
        StringBuilder sb = new StringBuilder();
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < target.length(); i++) {
            sb.append('a');
            // if (sb.charAt(i) == target.charAt(i)) {
            //     ans.add(sb.toString());
            //     continue;
            // } else {
                ans.add(sb.toString());
                char ch = sb.charAt(i);
                while (sb.charAt(i) != target.charAt(i)) {
                    sb.deleteCharAt(i);
                    ch = (char) ('a' + (ch - 'a' + 1) % 26);
                    sb.append(ch);
                    ans.add(sb.toString());
                }
            // }
        }
        return ans;
    }
}