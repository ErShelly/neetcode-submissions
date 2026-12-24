class Solution {
    public int trap(int[] height) {
        Deque<Integer> stack = new ArrayDeque<>();
        int total = 0;

        for(int i=0; i<height.length; i++){
            while(!stack.isEmpty() && height[i] > height[stack.peek()]){
                int bottom = stack.pop();
                if(stack.isEmpty()) break;

                int left = stack.peek();

                int w = i - left - 1;
                int h = Math.min(height[left], height[i]) - height[bottom];
                total += w * h;
            }
            stack.push(i);
        }
        return total;
    }
}
