class Solution {
    public boolean isValid(String s) {
        
        Deque<Character> stk = new ArrayDeque<>();

        if(s.length()<2)
            return false;

        for(char ch : s.toCharArray()){

            if(ch=='(' || ch=='{' || ch=='['){
                stk.push(ch);
            }
            else if(!stk.isEmpty()){
                char cb = stk.pop();
                if((cb=='('&& ch==')') || (cb=='{'&& ch=='}') || (cb=='['&& ch==']') )
                    continue;
                return false;
            }
            else
                return false;
        }
        
        if(stk.isEmpty())
            return true;
        return false;
    }
}