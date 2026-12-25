class MinStack {
    private Stack<Long> stack;
    private long minEl;

    public MinStack() {
        stack = new Stack<>();
    }

    public void push(int val) {
        long x = val;

        if (stack.isEmpty()) {
            stack.push(x);
            minEl = x;
        } else if (x < minEl) {
            stack.push(2 * x - minEl);
            minEl = x;
        } else {
            stack.push(x);
        }
    }

    public void pop() {
        if (!stack.isEmpty()) {
            long x = stack.pop();
            if (x < minEl) {
                minEl = 2 * minEl - x;
            }
        }
    }

    public int top() {
        if (stack.isEmpty())
            return -1;
        long x = stack.peek();
        if (x < minEl) {
            return (int) minEl;
        }
        return (int) x;
    }

    public int getMin() {
        if (stack.isEmpty())
            return -1;
        return (int) minEl;
    }
}
