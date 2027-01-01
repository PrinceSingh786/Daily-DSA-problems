class Solution {
    public int coinChange(int[] coins, int A) {
        int n = coins.length, dp[][] = new int[n][A+1];

        Arrays.fill(dp[0], Integer.MAX_VALUE);

        for(int a=0;a<=A;a++)
            if(a%coins[0]==0) dp[0][a] = a/coins[0];

        for(int i=1;i<n;i++){
            for(int j=0;j<=A;j++){
                int notTake = dp[i-1][j];
                int take = Integer.MAX_VALUE;

                if(coins[i]<=j && dp[i][j-coins[i]]!=Integer.MAX_VALUE)
                    take = 1+dp[i][j-coins[i]];

                dp[i][j] = Math.min(take,notTake);
            }
        }

        return dp[n-1][A]==Integer.MAX_VALUE ? -1 : dp[n-1][A];
    }
}