class Solution {
    public int maxDepth(String s) {
        Stack<Character> st = new Stack<>();
        char[] a = s.toCharArray();
        int max = 0;
        for(int i = 0;i < s.length(); i++){
            if(a[i]=='('){
                st.push(a[i]);
            }
            if(a[i]==')'){
                st.pop();
            }
            max = Math.max(max, st.size());
        }
        return max;
    }
}