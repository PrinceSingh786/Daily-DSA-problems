class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        int n1 = nums1.length , n2 = nums2.length , i=n2-1;
        int temp[] = new int[n2];
        for(;i>=0;i--){
            while(!st.isEmpty() && st.peek()<nums2[i])st.pop();
            if(st.isEmpty())temp[i] = -1;
            else temp[i] = st.peek();
            st.push(nums2[i]);
        }
        int ans[] = new int[n1];
        for(int j=0;j<n1;j++){
            int ind = 0;
                 for(int k=0;k<n2;k++){
                      if(nums1[j]==nums2[k]){
                        ind =k; break;
                      }
                 }
                 ans[j] = temp[ind];
        }
        return ans;
    }
}