class Solution {
    public int solve(int n,int amount , int []coins , int [][]dp){
        if(n<0 || amount<0) return 0;
        if(amount==0) return 1;
        if(dp[n][amount]!=-1) return dp[n][amount];
        
        int pick = solve(n , amount-coins[n] ,coins , dp);
        int notPick = solve(n-1 , amount , coins, dp);
         dp[n][amount] = pick+notPick;
         return dp[n][amount];
    }
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int [][]dp = new int[n][amount+1];
        for(int []x:dp){
            Arrays.fill(x,-1);
        }
        return solve( n-1 ,amount, coins , dp);
    }
}