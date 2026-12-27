class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int el1 = 0, el2 = 0, cnt1 = 0, cnt2 = 0;
        for(int i=0; i<nums.length; i++){
            if(el1 == nums[i]){
                cnt1++;
            }
            else if(el2 == nums[i]){
                cnt2++;
            }
            else if(cnt1 == 0 && nums[i] != el2){
                el1 = nums[i];
                cnt1 = 1;
            }
            else if(cnt2 == 0 && nums[i] != el1){
                el2 = nums[i];
                cnt2 = 1;
            }
            else{
                cnt1--;
                cnt2--;
            }
        }

        cnt1 = 0;
        cnt2 = 0;
        for (int num : nums) {
            if (num == el1) cnt1++;
            else if (num == el2) cnt2++;
        }

        List<Integer> result = new ArrayList<>();
        if (cnt1 > nums.length / 3) result.add(el1);
        if (cnt2 > nums.length / 3) result.add(el2);

        return result;
    }
}