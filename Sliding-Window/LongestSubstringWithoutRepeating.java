class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> map = new HashSet<>();
        int left=0;
        int max=0;
        for(int right=0;right<s.length();right++){
            char ch = s.charAt(right);
            while(map.contains(ch)){
                map.remove(s.charAt(left));
                left++;

            }
            map.add(ch);
            max=Math.max(right-left+1,max);
        }
        return max;
