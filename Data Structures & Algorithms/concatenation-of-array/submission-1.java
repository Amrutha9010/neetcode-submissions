class Solution {
    public int[] getConcatenation(int[] nums) {
        int arr[] = new int[2*nums.length];

        int ind = 0;
        for(int i=0; i<2; i++){
            for(int num : nums){
                arr[ind++] = num;
            }
        }
        
        // for(int i=0; i<nums.length; i++){
        //     arr[i] = nums[i];
        // }
        // for(int i=nums.length; i<arr.length; i++){
        //     arr[i] = nums[i-nums.length];
        // }
        return arr;
    }
}