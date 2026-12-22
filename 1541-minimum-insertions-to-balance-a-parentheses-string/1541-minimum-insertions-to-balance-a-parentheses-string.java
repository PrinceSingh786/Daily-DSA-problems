class Solution {
    public int minInsertions(String s) {
        int open = 0 , cnt = 0 , n =s.length();
        for(int i=0;i<n;i++){
            char c= s.charAt(i);
            if(c=='(')open++;
            else {
                if(open>0)open--;else cnt++;
                if(i+1<n && s.charAt(i+1)==')')i++;
                else cnt++;
            }
        }
        return open*2+cnt;
    }
}