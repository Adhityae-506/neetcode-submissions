class Solution {
    public int[] twoSum(int[] nums, int target) {
        int left = 0, right = 1;
        while(left < nums.length - 1){
            int sum = nums[left] + nums[right];

            if(sum == target){
                return new int[]{left, right};
            }
            right++;
            if(right == nums.length){
                left++;
                right = left + 1;
            }
        }
        return new int[]{-1, -1};
    }
}
