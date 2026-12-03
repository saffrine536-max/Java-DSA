class Solution {
    public String minWindow(String s, String t) {
        if(s.length()<t.length()){
            return "";
        }
        int count=0;
        int start=0;
        int left=0;
        int minlength=Integer.MAX_VALUE;
        HashMap<Character,Integer> map = new HashMap<>();
        for(char c:t.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        HashMap<Character,Integer> window = new HashMap<>();
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            window.put(ch,window.getOrDefault(ch,0)+1);
            if(map.containsKey(ch) && window.get(ch)<=map.get(ch)){
                count++;
            }
            while(count==t.length()){
                if(right-left+1<minlength){
                    minlength=right-left+1;
                    start=left;
                }
                char a = s.charAt(left);
                window.put(a,window.get(a)-1);
                if(map.containsKey(a) && window.get(a)<map.get(a)){
                    count--;
                }
                left++;
            }
        }
        if(minlength==Integer.MAX_VALUE){
            return "";
        }
        return s.substring(start,start+minlength);

        
    }
}
