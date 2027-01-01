class Solution {
    public int coinChange(int[] coins, int A) {
        int n = coins.length, dp[][] = new int[n][A+1];

        for(int i=0;i<n;i++)Arrays.fill(dp[i],-1);

        for(int a=0;a<=A;a++)
            if(a%coins[0]==0) dp[0][a] = a/coins[0];

        for(int i=1;i<n;i++){
            int coin = coins[i];

            for(int j=0;j<=A;j++){

                int notTake = dp[i-1][j];
                int take = Integer.MAX_VALUE;

                if(coin<=j && dp[i][j-coin]!=-1)
                    take = 1+dp[i][j-coin];

                if(take==Integer.MAX_VALUE && notTake==-1)
                    dp[i][j] = -1;
                else if(notTake==-1)
                    dp[i][j] = take;
                else if(take==Integer.MAX_VALUE)
                    dp[i][j] = notTake;
                else
                    dp[i][j] = Math.min(take,notTake);
            }
        }

        return dp[n-1][A];
    }
}