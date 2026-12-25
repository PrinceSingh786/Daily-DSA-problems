class Solution {
    public long subArrayRanges(int[] arr) {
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
            sum = (sum+(long)left*right*arr[i]);
        }
        int nge[] =new int[n]  , pge[] =new int[n];
        Stack<Integer> st3 = new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st3.isEmpty() && arr[i]>arr[st3.peek()])st3.pop();
            nge[i] = st3.isEmpty()?n:st3.peek();
            st3.push(i);
        }
        Stack<Integer> st4 = new Stack<>();
        for(int i=0;i<n;i++){
            while(!st4.isEmpty() && arr[i]>=arr[st4.peek()])st4.pop();
            pge[i] = st4.isEmpty()?-1:st4.peek();
            st4.push(i);
        }
        long sum2 = 0;
        for(int i=0;i<n;i++){
            int left = i - pge[i];
            int right = nge[i] - i;
            sum2 = (sum2+(long)left*right*arr[i]);
        }
        return sum2-sum;
    }
}