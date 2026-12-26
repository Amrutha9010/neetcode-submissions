class Solution {
    public int[] productExceptSelf(int[] nums) {
        int zeros = 0;
        long pro = 1;
        int arr[] = new int[nums.length];
        for(int i=0; i<nums.length; i++){
            if(nums[i] != 0){
                pro *= nums[i];
            }
            else{
                zeros++;
            }

            if(zeros >= 2){
                return arr;
            }
        }
        
        for(int i=0; i<nums.length; i++){
            if(zeros > 0){
                if(nums[i] == 0){
                    arr[i] = (int)pro;
                    break;
                }
            }
            else{
                arr[i] = (int)(pro/nums[i]);
            }
        }

        return arr;
    }
}  
