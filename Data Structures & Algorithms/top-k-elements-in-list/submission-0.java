class Solution {
    public int[] topKFrequent(int[] nums, int k) {
         HashMap<Integer, Integer> freqMap = new HashMap<>();

        for(int num: nums){
            freqMap.put(num, freqMap.getOrDefault(num, 0)+1);
        }

        List<Integer> list = new ArrayList<>(freqMap.keySet());
        list.sort((a,b) -> freqMap.get(b) - freqMap.get(a));

        System.out.println(list);

        int[] res = new int[k];
        for(int i=0; i<k; i++){
           res[i] = list.get(i);
        }
       return res;
    
    }
}
