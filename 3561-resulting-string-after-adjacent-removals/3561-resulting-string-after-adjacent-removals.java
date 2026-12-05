class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();

        for(int i=0; i<s.length(); i++){
            if(!stack.isEmpty()){
                if(Math.abs(stack.peek()-s.charAt(i))==1 || Math.abs    (stack.peek()-s.charAt(i))==25 ){
                    stack.pop();
                }
                else{
                    stack.push(s.charAt(i));
                }
            }
            else{
                stack.push(s.charAt(i));
            }
        }
        StringBuilder sb = new StringBuilder(stack.size());
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        String result = sb.reverse().toString();
        return result;
        
    }
}