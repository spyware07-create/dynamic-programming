class dp3_houseRob {
    public static int houseRob(int[] nums){
        int len = nums.length;
        if(len ==0) return 0;
        if(len == 1) return nums[0];

        int[] dp = new int[len];

        //base case
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        //condition : no adjacent house
        for(int i = 2 ; i<len ; i++){
            dp[i] = Math.max(dp[i-1] , nums[i] + dp[i-2]);
        }
        return dp[len-1];
    }
    public static void main(String[] args){
        int[] cost = {1,2,3,1};
        int ans = houseRob(cost);
        System.out.println(ans);
    }
}
