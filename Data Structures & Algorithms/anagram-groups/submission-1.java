class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       HashMap<String, List<String>> map = new HashMap<>();

        for(String s: strs){
            char[] sChar = s.toCharArray();
            
            int[] arr = new int[26];

            for(char c : sChar){
                arr[c-'a']++;
            }

            StringBuilder key = new StringBuilder();
            for(int freq: arr){
                key.append(freq).append("#");
            }

            map.putIfAbsent(key.toString(), new ArrayList<>());
            map.get(key.toString()).add(s);
        }

        return new ArrayList<>(map.values()); 
    }
}
