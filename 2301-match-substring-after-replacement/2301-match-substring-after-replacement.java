class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        
        int n = s.length();
        int m = sub.length();

        boolean[][] map = new boolean[128][128];

        for(char[] pair : mappings) {
            map[pair[0]][pair[1]] = true;
        }

        for(int i=0; i <= n - m; i++) {

            boolean isValid = true;

            for(int j=0; j < m; j++) {

                char original = sub.charAt(j);
                char target = s.charAt(i + j);

                if(original != target && !map[original][target]) {
                    isValid = false;
                    break;
                }
            }
            if(isValid) {
                return true;
            }
        }
        return false;
    }
}