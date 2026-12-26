class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        int arr[][] = new int[map.size()][2];
        int ind = 0;
        for(int i : map.keySet()){
            arr[ind][0] = i;
            arr[ind][1] = map.get(i);
            ind++;
        }

        Arrays.sort(arr,(a,b) -> Integer.compare(b[1],a[1]));

        int ans[] = new int[k];
        for(int i=0; i<k; i++){
            ans[i] = arr[i][0];
        }
        return ans;
    }
}
