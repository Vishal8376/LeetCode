/*class Solution {
    public int[] sortedSquares(int[] nums) {
        for(int i = 0; i < nums.length ; i++)
            nums[i] *= nums[i];
        
        if(nums.length == 1)
            return nums;
        
        int left = 0;
        int right = nums.length - 1;
        while(left <= right && right > 0){
            if(left == right){
                left = 0;
                right--;
            }

            if(nums[left] > nums[right]){
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;

                left = 0;
                right--;
            }
            else
                left++;
        }

        return nums;
    }
}
*/

class Solution {
    public int[] sortedSquares(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        if(nums.length == 1)
            return new int[] {nums[0] * nums[0]};

        int[] ans = new int[nums.length];
        for(int i = nums.length - 1 ; i >= 0; i--){
            if(Math.abs(nums[left]) > Math.abs(nums[right])){
                ans[i] = nums[left] * nums[left];
                left++;
            }
            else{
                ans[i] = nums[right] * nums[right];
                right--;
            }
        }

        return ans;
    }
}