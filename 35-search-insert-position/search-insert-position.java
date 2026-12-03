class Solution {
    public int searchInsert(int[] nums, int target) {
        int ind = 0;
        for(ind = 0; ind < nums.length && nums[ind] < target; ind++);
        return ind;
    }
}