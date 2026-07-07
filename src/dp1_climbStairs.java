class dp1_climbStairs {
    static public int climbStairs(int n){
        if(n<=1) return 1;
        int[] dp = new int[n+1];

        //base case
        dp[0] = 1; //1 way to start
        dp[1] = 1; //1 way to reach step 1

        for(int i = 2; i<= n ; i++){
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }
    public static void main(String[] args){
        int ans = climbStairs(5);
        System.out.println(ans);
    }
}
