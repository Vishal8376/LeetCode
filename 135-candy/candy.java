class Solution {
    public int candy(int[] nums) {
        if(nums.length == 1)
            return 1;
        
        int[] candies = new int[nums.length];
        Arrays.fill(candies , 1);


        for(int i = 1; i < nums.length ; i++){
            if(nums[i] > nums[i - 1]){
                candies[i] = candies[i - 1] + 1;
            }
        }

        for (int i = nums.length - 1; i > 0; i--) {
            if (nums[i - 1] > nums[i]) {
                candies[i - 1] = Math.max(candies[i - 1], candies[i] + 1);
            }
        }

        int sum = 0;
        for(int num : candies)
            sum += num;

        return sum;
    }
}