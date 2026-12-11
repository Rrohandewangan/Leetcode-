class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        
        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        int j=0;

        for(int i=0; i<n; i++) {

            while(j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if(j < m) {
                left[i + 1] = j + 1;
                j++;
            }
            else {
                left[i + 1] = m;
            }
        }

        j = m - 1;
        right[n] = m;

        for(int i= n - 1; i >= 0; i--) {

            while(j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            right[i] = j;

            if(j >= 0) {
                j--;
            }
        }

        for(int i=0; i<n; i++) {

            if(left[i] < right[i + 1]) {
                return true;
            }
        }

        return false;

    }
}