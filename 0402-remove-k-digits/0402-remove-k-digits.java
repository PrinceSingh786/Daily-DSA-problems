class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> st =new Stack<>();
        StringBuilder sb = new StringBuilder();
        for(char c:num.toCharArray()){
            while(k>0 && !st.isEmpty() && (st.peek()>c || st.peek()==0)){
                st.pop(); k--;
            }
            if(c=='0' && st.isEmpty())continue;
            st.push(c);
        }
        while(k-->0 && !st.isEmpty())st.pop();
        if(st.isEmpty())return "0";
        while(!st.isEmpty())sb.append(st.pop());
        return sb.reverse().toString();
    }
}