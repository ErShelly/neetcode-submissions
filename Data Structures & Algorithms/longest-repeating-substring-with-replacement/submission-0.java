class Solution {
    public int characterReplacement(String s, int k) {
        int best = 0;
        int[] count = new int[26];
        int maxFreq = 0;

        int l = 0, r = 0;
        while (r < s.length()) {
            int c = s.charAt(r) - 'A';
            count[c]++;

            maxFreq = Math.max(maxFreq, count[c]);

            while((r-l+1) - maxFreq > k){
                count[s.charAt(l) - 'A']--;
                l++;
            }

            best = Math.max(best, (r - l + 1));
            r++;

        }

    return best;
    }
}
