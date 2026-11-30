class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(c==')' || c=='}' || c==']'){
                if(st.isEmpty())return false;
                char pre = st.peek();
                if(c==')'  && pre!='(' || c=='}' && pre!='{' || c==']' && pre!='[')return false;
                st.pop();
            }else st.push(c);
        }
        return st.isEmpty();
    }
}