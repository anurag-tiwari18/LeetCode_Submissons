class Solution {
    public boolean strongPasswordCheckerII(String password) {
        //cond -1 length > 8
        if(password.length() < 8) return false;
        boolean lower = false;
        boolean upper = false;
        boolean digit = false;
        boolean special = false;
        char lst = '\0';
        for(char ch : password.toCharArray()){
            if(lst != '\0'){
                if(ch == lst) return false;
            }
            if(Character.isLowerCase(ch)) lower = true;

            else if(Character.isUpperCase(ch)) upper = true;

            else if(Character.isDigit(ch)) digit = true;

            else special = true;
            
            lst = ch;
        }

        return (lower && upper && digit && special);
    }
}