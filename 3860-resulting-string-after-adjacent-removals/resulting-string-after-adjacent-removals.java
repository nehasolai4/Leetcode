class Solution {
    public String resultingString(String s) {
        
        Deque<Character> stk = new ArrayDeque<>();

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(!stk.isEmpty()){
                
                if(ch+1==stk.peek() || ch-1==stk.peek() ||
                ((ch=='a' && stk.peek()=='z')||(ch=='z' && stk.peek()=='a')))
                    stk.pop();
                else
                    stk.push(ch);

            }
            else{
                stk.push(ch);
            }
        }

        StringBuilder res = new StringBuilder();

        while(!stk.isEmpty()){
             res.append(stk.removeLast());
        }

        return res.toString();

    }
}