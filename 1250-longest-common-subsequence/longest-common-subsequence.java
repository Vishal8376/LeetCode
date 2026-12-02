class Solution {

    public int dpHelper(String s1, String s2, int[][] dp, int i, int j) {

        if(i < 0 || j < 0)
            return 0;

        if(dp[i][j] != -1)
            return dp[i][j];

        if(s1.charAt(i) == s2.charAt(j))
            return dp[i][j] = 1 + dpHelper(s1, s2, dp, i-1, j-1);

        else
            return dp[i][j] = Math.max(
                dpHelper(s1, s2, dp, i, j-1),
                dpHelper(s1, s2, dp, i-1, j)
            );
    }

    public int longestCommonSubsequence(String text1, String text2) {

        int n = text1.length();
        int m = text2.length();

        int[][] dp = new int[n][m];

        for(int[] row : dp)
            Arrays.fill(row, -1);

        return dpHelper(text1, text2, dp, n-1, m-1);
    }
}