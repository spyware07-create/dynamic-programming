class dp2_mincostCS {
    public static int climbStairs(int[] cost){
        if(cost.length <= 1) return 0;
        int len = cost.length;
        int[] dp = new int[len];
        //base case
        dp[0] = cost[0];
        dp[1] = cost[1] + cost[0];

        for(int i = 2 ; i< len ; i++){
            dp[i] = cost[i] + Math.min(dp[i-1] , dp[i-2]);
        }
        //top can be reched from last or second last step
        return Math.min(dp[len-1] , dp[len-2]);
    }
    public static void main(String[] args){
        int[] cost = {10,15,20};
        int ans = climbStairs(cost);
        System.out.println(ans);
    }
}
