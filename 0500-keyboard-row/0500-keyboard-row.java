class Solution {
    public String[] findWords(String[] words) {
        List<String> ans = new ArrayList<>();

        String r1 = "qwertyuiop";
        String r2 = "asdfghjkl";
        String r3 = "zxcvbnm";

        for (String s : words) {

            boolean R1 = false;
            boolean R2 = false;
            boolean R3 = false;

            char ch = Character.toLowerCase(s.charAt(0));

            if (r1.contains(String.valueOf(ch))) R1 = true;
            else if (r2.contains(String.valueOf(ch))) R2 = true;
            else R3 = true;

            boolean flag = true;

            for (int i = 1; i < s.length(); i++) {

                char chr = Character.toLowerCase(s.charAt(i));

                if (R1 && !r1.contains(String.valueOf(chr))) {
                    flag = false;
                    break;
                }
                else if (R2 && !r2.contains(String.valueOf(chr))) {
                    flag = false;
                    break;
                }
                else if (R3 && !r3.contains(String.valueOf(chr))) {
                    flag = false;
                    break;
                }
            }

            if (flag) ans.add(s);
        }

        // return ans.toArray(new String[0]);\
        String[] Ans = new String[ans.size()];
        ans.toArray(Ans);

        return Ans;
    }
}