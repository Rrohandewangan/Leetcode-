class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        if(n == 1) return 0;

        int i = 0;
        int j = n - i - 1;

        while (i <= j) {
            char a = s.charAt(i);
            char b = s.charAt(j);

            if (a == b) {
                return i;
            }
                

            i++;
            j--;
        }
        return -1;
    }
}