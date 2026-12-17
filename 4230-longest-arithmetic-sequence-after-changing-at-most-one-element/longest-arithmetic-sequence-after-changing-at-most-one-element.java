class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] pref = new int[n];
        int[] suff = new int[n];
        Arrays.fill(pref, 2);
        Arrays.fill(suff, 2);
        pref[0] = 1;
        suff[n - 1] = 1;

        int maxLen = 2;

        // Longest arithmetic subarray ending at i
        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                pref[i] = pref[i - 1] + 1;
            }
            maxLen = Math.max(maxLen, pref[i]);
        }

        // Longest arithmetic subarray starting at i
        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            }
        }

        // Changing either endpoint extends the adjacent run by 1
        maxLen = Math.max(maxLen, Math.max(suff[1] + 1, pref[n - 2] + 1));

        // Try modifying nums[i] at each interior index
        for (int i = 1; i < n - 1; i++) {
            // Option 1: Extend only left or only right
            maxLen = Math.max(maxLen, Math.max(pref[i - 1] + 1, suff[i + 1] + 1));

            // Option 2: Bridge both sides if the gap is even
            long gap = (long) nums[i + 1] - nums[i - 1];
            if (gap % 2 == 0) {
                long step = gap / 2;
                int leftPart = (i >= 2 && (long) nums[i - 1] - nums[i - 2] == step) ? pref[i - 1] : 1;
                int rightPart = (i <= n - 3 && (long) nums[i + 2] - nums[i + 1] == step) ? suff[i + 1] : 1;
                maxLen = Math.max(maxLen, leftPart + 1 + rightPart);
            }
        }

        return maxLen;
    }
}