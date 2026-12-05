class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        for(char c : s.toCharArray()){
            if(stack.size() != 0){
                if(stack.peek() == (char)((int)c + 1) || stack.peek() == (char)((int)c - 1) || (c == 'a' && stack.peek() == 'z') || (c == 'z' && stack.peek() == 'a') ){
                    stack.pop();
                }else{
                    stack.push(c);
                }
            }else{
                stack.push(c);
            }
        }
        StringBuilder sb = new StringBuilder();

        while(stack.size() != 0){
            sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }
}