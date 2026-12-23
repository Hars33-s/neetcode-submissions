class Solution {
    public int evalRPN(String[] tokens) {
      Stack<Integer> stk=new Stack<>();
      for(String s:tokens){
        if(s.equals("+")){
            int c1=stk.pop();
            int c2=stk.pop();
            c1=c2 + c1;
            stk.push(c1);
            }
        else if(s.equals("-")){
            int c1=stk.pop();
            int c2=stk.pop();
            c1=c2 - c1;
            stk.push(c1);
            }
        else if(s.equals("*")){
            int c1=stk.pop();
            int c2=stk.pop();
            c1=c2 * c1;
            stk.push(c1);
            }
        else if(s.equals("/")){
            int c1=stk.pop();
            int c2=stk.pop();
            c1=c2 / c1;
            stk.push(c1);
            }
        else {
            stk.push(Integer.valueOf(s));
            }
        }
    return stk.peek();
}
}