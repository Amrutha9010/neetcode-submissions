class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Optimal

        int arr[][] = new int[nums.length][2];
        for(int i=0; i<nums.length; i++){
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }

        Arrays.sort(arr, (a,b) -> Integer.compare(a[0],b[0]));
        int l = 0, r = arr.length-1;
        while(l < r){
            int sum = arr[l][0] + arr[r][0];
            if(sum < target){
                l++;
            }
            else if(sum > target){
                r--;
            }
            else {
                int a = arr[l][1];
                int b = arr[r][1];

                return new int[]{Math.min(a, b), Math.max(a, b)};
            }
        }

        return new int[]{-1,-1};
    }
}
