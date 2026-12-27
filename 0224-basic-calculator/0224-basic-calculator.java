class Solution {
    public int calculate(String s) {
        int res = 0 , curr = 0, sign = 1;
        Stack<Integer> st = new Stack<>();
        for(char c:s.toCharArray()){
            if(Character.isDigit(c))curr=curr*10+(c-'0');
            else if(c=='+'){
                res+=curr*sign;
                curr = 0; sign = 1;
            }else if(c=='-'){
                res+=curr*sign;curr=0; sign = -1;
            }else if(c=='('){
                st.push(res);
                st.push(sign);
                res = 0 ; curr = 0 ; sign = 1;
            }else if(c==')'){
                res+=curr*sign;
                curr= 0;res = res*st.pop(); res+=st.pop();
            }
        }
        res += curr*sign;
        return res;
    }
}