class Solution {
    public int minDeletionSize(String[] strs) {
        int cnt = 0;
        int idx = 0;

        while (idx < strs[0].length()) {
            for (int i = 1; i < strs.length; i++) {
                int prev = strs[i - 1].charAt(idx) - 'a';
                int curr = strs[i].charAt(idx) - 'a';

                if (curr - prev < 0) {
                    cnt++;
                    break;
                }
            }
        idx++;
        }
        return cnt;
    }
}