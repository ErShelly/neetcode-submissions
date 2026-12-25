class Solution {
    public boolean isValid(String s) {
        if(s.length()%2 != 0) return false;
        char[] sArray = s.toCharArray();
        
        Stack<Character> stack = new Stack<>();

        for(char c : sArray){
            if(c == '(' || c == '{' || c == '[') {
                stack.push(c);
                continue;
            }

            if(stack.isEmpty()) return false;

            switch(c) {
                case '}':
                   if(stack.peek() != '{') return false;
                   stack.pop();
                   break;

                 case ')':
                   if(stack.peek() != '(') return false;
                   stack.pop();
                   break;

                 case ']':
                   if(stack.peek() != '[') return false;
                   stack.pop(); 
                   break; 
            }
        }

        if(stack.isEmpty()) return true;

        return false;
    }
}
