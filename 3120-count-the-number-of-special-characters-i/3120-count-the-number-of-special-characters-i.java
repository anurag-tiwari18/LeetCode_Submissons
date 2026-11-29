class Solution {
    public int numberOfSpecialChars(String word) {
        Set<Character> set = new HashSet<>();

        for(char ch : word.toCharArray()) set.add(ch);

        int cnt = 0;
        for(char ch : set){
            if(Character.isUpperCase(ch)){
                if(set.contains(Character.toLowerCase(ch))) cnt++;
            }
            else  if(set.contains(Character.toUpperCase(ch))) cnt++;
        }

        return cnt/2;
    }
}