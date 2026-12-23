class Solution {
    public int majorityElement(int[] nums) {
        // Better 1
        Arrays.sort(nums);
        return nums[nums.length/2];
    }
}