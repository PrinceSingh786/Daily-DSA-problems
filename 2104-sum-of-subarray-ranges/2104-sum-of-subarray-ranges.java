
class Solution {
    public long subArrayRanges(int[] arr) {
        int n = arr.length;
        int[] st = new int[n];
        long min = 0, max = 0;

        // Sum of subarray minimums
        int top = -1;
        for(int i=0;i<=n;i++){
            while(top>=0 && (i==n || arr[st[top]]>arr[i])){
                int j = st[top--];
                int left = top<0 ? j+1 : j-st[top];
                int right = i-j;
                min += (long)left*right*arr[j];
            }
            if(i<n) st[++top]=i;
        }

        // Sum of subarray maximums
        top = -1;
        for(int i=0;i<=n;i++){
            while(top>=0 && (i==n || arr[st[top]]<arr[i])){
                int j = st[top--];
                int left = top<0 ? j+1 : j-st[top];
                int right = i-j;
                max += (long)left*right*arr[j];
            }
            if(i<n) st[++top]=i;
        }

        return max-min;
    }
}
