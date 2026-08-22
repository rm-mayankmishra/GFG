class Solution {
    public static String reverseString(String s) {
        // code here
        int n = s.length() - 1;
        String rev = "";
        for(int i = n; i>=0; i--){
            rev += s.charAt(i);
        }
        return rev;
    }
}