class Solution {
	public boolean checkInclusion(String s1, String s2) {
		if(s1.length() > s2.length()) return false;
		int[] s1freqArr = new int[26];
		int[] windowFreq = new int[26];
		int windowSize = s1.length();
		int l = 0, r = 0;
		for(int i = 0; i < s1.length(); i++) {
			s1freqArr[s1.charAt(i) - 'a']++;
		}
		while(r < s2.length()) {
			int c = s2.charAt(r) - 'a';
			if(s1freqArr[c] == 0) {
				windowFreq = new int[26];
				l = r + 1;
				r++;
				continue;
			}
			windowFreq[s2.charAt(r) - 'a']++;
			while(windowFreq[c] > s1freqArr[c]) {
				int left = s2.charAt(l) - 'a';
				windowFreq[left]--;
				l++;
			}
			if(r - l + 1 == windowSize) {
				boolean isMatch = true;
				for(int i = 0; i < 26; i++) {
					if(s1freqArr[i] != windowFreq[i]) {
						isMatch = false;
						break;
					}
				}
				if(isMatch) return true;
			}
            r++;
		}
		return false;
	}
}