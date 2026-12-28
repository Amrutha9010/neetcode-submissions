class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums,0,nums.length-1);
        return nums;
    }

    public void mergeSort(int[] nums,int low, int high){
        if(low < high){
            int mid = low + (high - low)/2;
            mergeSort(nums,low,mid);
            mergeSort(nums,mid+1,high);
            merge(nums,low,mid,high);
        }
    }

    public void merge(int[] nums,int low, int mid, int high){
        int temp[] = new int[high-low+1];
        int ind = 0, l = low, h = mid+1;
        while(l <= mid && h <= high){
            if(nums[l] <= nums[h]){
                temp[ind++] = nums[l++];
            }
            else{
                temp[ind++] = nums[h++];
            }
        }

        while(l <= mid){
            temp[ind++] = nums[l++];
        }

        while(h <= high){
            temp[ind++] = nums[h++];
        }

        ind = 0;
        for(int i=low; i<=high; i++){
            nums[i] = temp[ind++];
        }
    }
}