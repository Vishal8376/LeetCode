class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int min = Integer.MAX_VALUE;
        int minSum = 0;
        for(int i = 0 ; i < nums.length - 2 ; i++){
            for(int j = i + 1; j < nums.length - 1; j++){
                for(int k = j + 1; k < nums.length; k++){
                    int sum = nums[i] + nums[j] + nums[k];
                    if(Math.abs(sum - target) < min){
                        min = Math.abs(sum - target);
                        minSum = sum;
                    }
                }
            }
        }
        return minSum;
    }
}