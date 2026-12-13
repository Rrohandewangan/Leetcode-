class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(s);

        for(int i = 1; i < s.length(); i+=2) {

            char shifted = (char)(s.charAt(i-1) + (s.charAt(i) - '0'));

            sb.setCharAt(i, shifted);
        }

        return sb.toString();
    }
}