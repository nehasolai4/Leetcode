class Solution {
    public int longestValidParentheses(String s) {
        
        int res = 0;

        Deque<Integer> stk = new ArrayDeque<>();

        stk.push(-1);

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(ch=='(')
                stk.push(i);
            else{
                stk.pop();
                if(stk.isEmpty())
                    stk.push(i);
                else{
                    res=Math.max(res,i-stk.peek());
                }
            }
            
        }
        return res;
    }
}