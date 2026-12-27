class Solution {
    public int calculate(String s) {
        if(s==null || s.length()==0)return 0;
        Stack<Integer> st = new Stack<>();
        int i= 0 , num = 0;
        char sign ='+';
        for(char c:s.toCharArray()){
            if(Character.isDigit(c))num = num*10+(c-'0');
            if((c!=' ' && !Character.isDigit(c)) || i==s.length()-1){
                if(sign=='+')st.push(num);
                else if(sign=='-')st.push(-num);
                else if(sign=='*')st.push(st.pop()*num);
                else if(sign=='/')st.push(st.pop()/num);
                sign = c; num =0;
            }
            i++;
        }
        int res = 0;
        for(int x:st)res+= x;
        return res;
    }
}