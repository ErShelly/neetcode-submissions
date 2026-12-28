class Solution {
	public boolean checkInclusion(String s1, String s2) {
		if(s1.length() > s2.length() || s1.length() == 0) return false;
		
        int[] s1freqArr = new int[26];
        int[] windowFreq = new int[26];

        for(int i=0; i<s1.length(); i++){
            s1freqArr[s1.charAt(i) - 'a']++;
            windowFreq[s2.charAt(i) - 'a']++;
        }

        for(int i=0; i<=s2.length() - s1.length(); i++){
            if(matches(s1freqArr, windowFreq)) return true;

            if(i + s1.length() < s2.length()){
                windowFreq[s2.charAt(i) - 'a']--;
                windowFreq[s2.charAt(i + s1.length()) - 'a']++;

            }
        }


		return false;
	}

    private boolean matches(int[] a, int[] b){
        for(int i=0; i<a.length; i++){
            if(a[i] != b[i]) return false;
        }

        return true;

    }
}