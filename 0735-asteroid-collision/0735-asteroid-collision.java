class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for(int a:asteroids){
            while(a<0 && !st.isEmpty() && st.peek()>0 && st.peek()<(-a))st.pop();
            if(a>0 || st.isEmpty() || st.peek()<0)st.push(a);
            else if(-a==st.peek())st.pop();
        }
        int n = st.size() , ans[] = new int[n];
        for(int i=n-1;i>=0;i--)ans[i]=st.pop();
        return ans;
    }
}