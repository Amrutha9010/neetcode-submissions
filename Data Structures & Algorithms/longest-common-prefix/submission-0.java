class Solution {
    public String longestCommonPrefix(String[] strs) {
        String s = strs[0];
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            for(int j=1; j<strs.length; j++){
                if(strs[j].length() <= i || strs[j].charAt(i) != ch){
                    return s.substring(0,i);
                }
            }
        }
        return s;
    }
}