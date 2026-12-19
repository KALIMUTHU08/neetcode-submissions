class Solution {
    public String reversePrefix(String word, char c) {
        char[] ch = word.toCharArray();
        Stack<Character> st = new Stack<>();
        int a = 0;
        for(int i = 0;i<ch.length;i++){
            if(ch[i]==c){
                st.push(ch[i]);
                a = 1;
                break;
            }
            st.push(ch[i]);
        }
        if(a==0) return word;
        int j = 0;
        while(!st.isEmpty()){
            ch[j++] = st.pop(); 
        }
        return new String(ch);
    }
}