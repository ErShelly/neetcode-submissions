class Solution {
    public boolean isAnagram(String s, String t) {
        int len1 = s.length();
        int len2 = t.length();
        if(len1 != len2) return false;

        int[] store = new int[26];

        for(int i=0; i<len1; i++){
            store[s.charAt(i) - 'a']++;
            store[t.charAt(i) - 'a']--;
        }

        for (int n : store) if(n != 0) {return false;}

        return true;
    }
}
