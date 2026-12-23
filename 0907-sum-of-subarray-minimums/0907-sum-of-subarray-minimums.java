class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length , nse[] = new int[n] , pse[] = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[i]<arr[st.peek()])st.pop();
            nse[i] = st.isEmpty()?n:st.peek();
            st.push(i);
        }
        Stack<Integer> st2 = new Stack<>();
        for(int i=0;i<n;i++){
            while(!st2.isEmpty() && arr[i]<=arr[st2.peek()])st2.pop();
            pse[i] = st2.isEmpty()?-1:st2.peek();
            st2.push(i);
        }
        long sum = 0;
        for(int i=0;i<n;i++){
            int left = i - pse[i];
            int right = nse[i] - i;
            sum = (sum+(long)left*right*arr[i])%1_000_000_007;
        }
        return (int)sum;

    }
}