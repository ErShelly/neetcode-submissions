class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int maxLen=0,len=0;
        int l=0, r=0;

        while(r<s.length()){
            if(!set.contains(s.charAt(r))){
                set.add(s.charAt(r));
                r++;
                len++;

                maxLen = Math.max(maxLen, len);
            } else {
                set.remove(s.charAt(l));
                l++;
                len--;
            }
        }
        return maxLen;
    }
}
