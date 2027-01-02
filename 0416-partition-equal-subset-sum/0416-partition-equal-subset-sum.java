class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0 ,n = nums.length;
        for(int num:nums)sum+=num;
        if(sum%2==1)return false;
        int half = sum/2;
        boolean dp[]  = new boolean[half+1];
        dp[0] = true;
        for(int i=0;i<=half;i++)if(i==nums[0])dp[i] = true;
        for(int i=1;i<n;i++){
            for(int j=half;j>=0;j--){
               if(nums[i]<=j && dp[j-nums[i]])dp[j] = true;
            }
        }
        return dp[half];
    }
}