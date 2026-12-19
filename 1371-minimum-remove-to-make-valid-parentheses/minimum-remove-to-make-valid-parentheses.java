class Solution {
    public String minRemoveToMakeValid(String s) {
        StringBuilder ans = new StringBuilder();
        Stack<Integer> st = new Stack<>();

        // First pass: Remove unmatched ')'
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') {
                st.push(ans.length());
                ans.append(c);
            }
            else if (c == ')') {
                if (!st.isEmpty()) {
                    st.pop();
                    ans.append(c);
                }
            }
            else {
                ans.append(c);
            }
        }

        // Second pass: Remove unmatched '('
        while (!st.isEmpty()) {
            ans.deleteCharAt(st.pop());
        }

        return ans.toString();
    }
}