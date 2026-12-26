class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int arr[][] = new int[nums.length][2];
        Arrays.sort(nums);
        arr[0][0] = nums[0];
        arr[0][1] = 1;
        int ind = 0;
        for(int i=1; i<nums.length; i++){
            if(arr[ind][0] == nums[i])
                arr[ind][1]++;
            else{
                arr[++ind][0] = nums[i];
                arr[ind][1]++;
            }
        }

        Arrays.sort(arr,0,ind+1,(a,b) -> Integer.compare(b[1],a[1]));

        int ans[] = new int[k];
        for(int i=0; i<k; i++){
            ans[i] = arr[i][0];
        }
        return ans;
    }
}
