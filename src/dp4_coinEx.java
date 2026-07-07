import java.util.Arrays;

public class dp4_coinEx {
    //bottom-up : uses previous min coin req for exchange.
    public static int coinEx(int[] coins, int amount) {
        int len = coins.length;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);//initializes data as "infinity"
        dp[0] = 0; //0 minimum coins for 0 amount.
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (i - coin >= 0) {//this condition makes sure you take coin value less than the amount.
                    dp[i] = Math.min(dp[i], 1 + dp[i - coin]); //here dp[i] = amount+1 (infinity initialization)
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount]; //dp[amount]=last element in dp
    }

    /*If we have a 2-cent coin and want to make 5 cents,
    we check the minimum coins needed for (5 - 2) = 3 cents, then add 1.
    */
    public static void main(String[] args) {
        int[] cost = {1,2,5};
        int ans = coinEx(cost , 4);
        System.out.println(ans);
    }
}
//Amount:          , 0,1,2,3,4,5
//"Coins {1, 2, 5}", 0,1,1,2,2,1