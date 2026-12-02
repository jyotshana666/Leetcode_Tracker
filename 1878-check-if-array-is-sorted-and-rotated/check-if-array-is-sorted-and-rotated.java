class Solution {
    public boolean check(int[] nums) {
        if(nums.length <= 1) {
            return true;
        }

        return sort(nums, 0, 1, 0);
    }

    private boolean sort(int[] nums, int left, int right, int drops) {
        if(right == nums.length) {
            if(nums[left] > nums[0]) {
                drops++;
            }
            return drops <= 1;
        }

        if(nums[left] > nums[right]) {
            drops++;
        }

        return sort(nums, left + 1, right + 1, drops);
    }
}