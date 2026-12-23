class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // optimal
        HashMap<String, List<String>> map = new HashMap<>();
        for(String s : strs){
            String str = getFreqString(s);
            if(!map.containsKey(str)){
                List<String> newList = new ArrayList<>();
                map.put(str, newList);
            }
            map.get(str).add(s);
        }
        return new ArrayList<>(map.values());
    }

    public String getFreqString(String s){
        int[] ch = new int[26];
        for(char c : s.toCharArray()){
            ch[c-'a']++;
        }

        StringBuilder sb = new StringBuilder();
        char alpha = 'a';
        for(int i : ch){
            sb.append(alpha);
            sb.append(i);
        }

        return sb.toString();
    }
}
