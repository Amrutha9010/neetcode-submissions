class Solution {
    public int[] sortArray(int[] nums) {
        quickSort(nums,0,nums.length-1);
        return nums;
    }

    public void quickSort(int[] nums,int low, int high){
        if(low < high){
            int p = pivot(nums,low,high);
            quickSort(nums,low,p-1);
            quickSort(nums,p+1,high);
        }
    }

    public int pivot(int[] nums,int low, int high){
        int p = nums[low], i = low, j = high;
        while(i < j){
            while(i <= high && nums[i] <= p){
                i++;
            }
            while(j >= low && nums[j] > p){
                j--;              
            }
            if(i < j){
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
            }
        }

        int temp = nums[j];
        nums[j] = nums[low];
        nums[low] = temp;

        return j;
    }
}