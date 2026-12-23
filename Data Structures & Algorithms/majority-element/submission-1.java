class Solution {
    public int majorityElement(int[] nums) {
        // Optimal
        int cnt = 0, el = 0;
        for(int i=0; i<nums.length; i++){
            if(cnt == 0){
                el = nums[i];
                cnt = 1;
            }
            else if(el == nums[i]){
                cnt++;
            }
            else{
                cnt--;
            }
        }

        cnt = 0;
        for(int i : nums){
            if(i == el) cnt++;
        }
        if(cnt > nums.length/2){
            return el;
        }
        return -1;
    }
}