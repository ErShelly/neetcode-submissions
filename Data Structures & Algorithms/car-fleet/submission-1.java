class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        double[] time = new double[target];

        for (int i = 0; i < position.length; i++) {
            time[position[i]] = (double) (target - position[i]) / speed[i];
        }

        int fleets = 0;
        double slowest = 0;

        for (int p = target - 1; p >= 0; p--) {
            if (time[p] > slowest) {
                slowest = time[p];
                fleets++;
            }
        }

        return fleets;
    }
}
