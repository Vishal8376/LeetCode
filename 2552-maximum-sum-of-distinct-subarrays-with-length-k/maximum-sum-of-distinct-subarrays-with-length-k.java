class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        long max = 0;
        long sum = 0;
        int left = 0;
        Set<Integer> set = new HashSet<>();

        for (int right = 0; right < nums.length; right++) {
            // Shrink window from the left until nums[right] is unique
            while (set.contains(nums[right])) {
                set.remove(nums[left]);
                sum -= nums[left];
                left++;
            }

            // Add the current element to the window
            set.add(nums[right]);
            sum += nums[right];

            // Check if window reached size k
            if (right - left + 1 == k) {
                max = Math.max(max, sum);
                // Slide window forward by removing the leftmost element
                set.remove(nums[left]);
                sum -= nums[left];
                left++;
            }
        }

        return max;
    }
}
