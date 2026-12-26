class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
      HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<position.length; i++){
            map.put(position[i], speed[i]);
        }

        List<Integer> positions = new ArrayList<>(map.keySet());
        positions.sort(Collections.reverseOrder());

        double[] arrivalTime = new double[position.length];
        for(int i=0; i<position.length; i++){
            int pos = positions.get(i);
            int sp = map.get(pos);

            arrivalTime[i] = (double) (target - pos)/sp;
        }

        int fleet = 1;
        double lastFleet = arrivalTime[0];
        for(int i =1; i<arrivalTime.length; i++){
            if(arrivalTime[i] > lastFleet){
                lastFleet = arrivalTime[i];
                fleet++;
            }
            
        }

        return fleet;  
    }
}
