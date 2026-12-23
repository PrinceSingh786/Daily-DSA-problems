
class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length, nse[] = new int[n], pse[] = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[i]<=arr[st.peek()])
                st.pop();
            nse[i] = st.isEmpty()?n:st.peek();
            st.push(i);
        }

        st.clear();

        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[i]<arr[st.peek()])
                st.pop();
            pse[i] = st.isEmpty()?-1:st.peek();
            st.push(i);
        }

        long sum = 0;
        for(int i=0;i<n;i++){
            long left = i-pse[i];
            long right = nse[i]-i;
            sum = (sum + left*right*arr[i])%1_000_000_007;
        }

        return (int)sum;
    }
}
