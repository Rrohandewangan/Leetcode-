class Solution {
    private boolean isAdjcent(char c1, char c2) {
        return (Math.abs(c1 - c2) == 1) || (Math.abs(c1 - c2) == 25);
    }

    public String resultingString(String s) {

        int n = s.length();
        Stack<Character> st = new Stack<>();
        for (char ch : s.toCharArray()) {

            if (!st.isEmpty() && isAdjcent(st.peek(), ch)) {
                st.pop();
            } else {
                st.push(ch);
            }
        }

        StringBuilder ans = new StringBuilder();
        while (!st.isEmpty()) {

            ans.append(st.pop());
        }

        ans.reverse();

        return ans.toString();

    }
}