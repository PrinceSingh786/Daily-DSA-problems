class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        int n1 = nums1.length , n2 = nums2.length , i=n2-1;
        int ng[] = new int[10001];
        for(;i>=0;i--){
            while(!st.isEmpty() && st.peek()<nums2[i])st.pop();
            if(st.isEmpty())ng[nums2[i]] = -1;
            else ng[nums2[i]] = st.peek();
            st.push(nums2[i]);
        }
        int ans[] = new int[n1];
        for(int j=0;j<n1;j++){
           ans[j] = ng[nums1[j]];
        }
        return ans;
    }
}