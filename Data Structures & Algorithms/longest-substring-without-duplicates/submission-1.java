class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int maxLen=0;
        int l=0, r=0;

        for(char c : s.toCharArray()){
            while(set.contains(c)){
                set.remove(s.charAt(l));
                l++;
            }

            set.add(c);

            maxLen = Math.max(maxLen, r-l+1);
            r++;
        }
        return maxLen;
    }
}
