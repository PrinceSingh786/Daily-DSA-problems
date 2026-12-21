class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length , dp[] = new int[n] , maxi =0;
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                if(nums[i]>nums[j])dp[i]=Math.max(dp[i],dp[j]+1);
            }
            maxi = Math.max(maxi,dp[i]);
        }
        return maxi+1;
    }
}