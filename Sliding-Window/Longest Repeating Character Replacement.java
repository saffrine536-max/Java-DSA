class Solution {
    public int characterReplacement(String s, int k) {
        int freq[] = new int[126];
        int maxlength=0;
        int maxx=0;
        int left=0;
        for(int right=0;right<s.length();right++){
            int index = s.charAt(right)-'A';
            freq[index]++;
            maxlength=Math.max(maxlength,freq[index]);
            int window=right-left+1;
            int replacement=window-maxlength;
            while(replacement>k){
                freq[s.charAt(left)-'A']--;
                left++;
                window=right-left+1;
                replacement=window-maxlength;
            }
            maxx=Math.max(maxx,right-left+1);
        }
        return maxx;
    }
}L
