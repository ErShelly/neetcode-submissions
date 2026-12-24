class Solution {
    public int maxArea(int[] heights) {
        int maxUnits = 0;
        int l = 0, r=heights.length-1;

        while(l < r) {
            int area = Math.min(heights[l], heights[r]) * (r-l);
            maxUnits = Math.max(area, maxUnits);
            if(heights[l] < heights[r]) l++;
            else r--;
        }

        return maxUnits;
    }
}
