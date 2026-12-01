class Solution {
    public int solve(int[] nums , int[] dp , int n){
        if(n == 0)
            return nums[0];
        else if(n == 1)
            return Math.max(nums[0] , nums[1]);
        
        if(dp[n] != -1)
            return dp[n];
        
        return dp[n] = Math.max(solve(nums , dp , n - 2) + nums[n] , solve(nums , dp , n - 1));
    }
    public int rob(int[] nums) {
        int[] dp = new int[nums.length + 1];
        Arrays.fill(dp , -1);

        return solve(nums , dp , nums.length - 1);

    }
}