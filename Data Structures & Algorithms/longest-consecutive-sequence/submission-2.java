class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i : nums){
            set.add(i);
        }

        int max = 0;
        for(int i : set){
            if(!set.contains(i-1)){
                int x = i, cnt = 1;
                while(set.contains(x+1)){
                    cnt++;
                    x++;
                }
                max = Math.max(max,cnt);
            }
        }
        return max;
    }
}
