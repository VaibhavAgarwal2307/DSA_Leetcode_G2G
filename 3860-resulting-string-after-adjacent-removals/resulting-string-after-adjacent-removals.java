class Solution {
    public String resultingString(String s) {
        
        Stack<Character> stack=new Stack<>();

        for(int i=0; i<s.length(); i++)
        {
            
                if(!stack.isEmpty() && (Math.abs(s.charAt(i)-stack.peek())==1 || Math.abs(s.charAt(i)-stack.peek())==25))
                stack.pop();

                else stack.push(s.charAt(i));
        }
   StringBuilder result=new StringBuilder();

   for(char ch: stack)
    result.append(ch);

        return result.toString();
    }
}