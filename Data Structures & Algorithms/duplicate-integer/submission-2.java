class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> hashSetInt = new HashSet<>();
        for(int num: nums){
            if(hashSetInt.add(num) == false){
                return true;
            }
        }

        return false;
    }
}