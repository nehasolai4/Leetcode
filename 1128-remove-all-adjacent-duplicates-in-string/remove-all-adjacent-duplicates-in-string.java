class Solution {
    public String removeDuplicates(String s) {
        
        Deque<Character> stk = new ArrayDeque<>();

        stk.push(s.charAt(0));
        for(int i=1;i<s.length();i++){
            
            char ch = s.charAt(i);

            if(stk.isEmpty() || ch!=stk.peek())
                stk.push(ch);

            else
                stk.pop(); 
        }

        String res="";
        for(char ch : stk){
            res = ch+res;
        }

        
        return res;
    }
}