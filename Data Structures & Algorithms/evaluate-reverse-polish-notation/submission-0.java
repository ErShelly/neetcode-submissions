class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for(String token : tokens){
            if(token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")){
                int token2 = st.pop();
                int token1 = st.pop();

                switch(token) {
                    case "*":
                       st.push(token1 * token2);
                       break;

                    case "+":
                       st.push(token1 + token2);
                       break;

                    case "-":
                       st.push(token1 - token2);
                       break;

                     case "/":
                       st.push(token1 / token2);
                       break;  
                }
            } else {
                st.push(Integer.parseInt(token));
            }
        }
        return st.pop();
    }
}
