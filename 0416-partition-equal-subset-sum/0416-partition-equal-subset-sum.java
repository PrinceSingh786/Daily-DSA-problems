class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0 ,n = nums.length;
        for(int num:nums)sum+=num;
        if(sum%2==1)return false;
        int half = sum/2;
        boolean dp[][] = new boolean[n][half + 1];
        dp[0][0] = true;
        for(int i=0;i<=half;i++){
           if(i==nums[0])dp[0][i] = true; 
        }
        for(int i=1;i<n;i++){
            for(int j=0;j<=half;j++){
                if(nums[i]<=j && dp[i-1][j-nums[i]])dp[i][j] = true;
                else dp[i][j] = dp[i-1][j];
            }
        }
        return dp[n-1][half];
    }
}