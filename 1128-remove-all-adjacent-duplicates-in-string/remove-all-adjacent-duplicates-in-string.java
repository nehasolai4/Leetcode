class Solution {
    public String removeDuplicates(String s) {
        
        Deque<Character> stk = new ArrayDeque<>();


        int ind=1;
        stk.push(s.charAt(0));
        while(ind<s.length()){
            
            char ch = s.charAt(ind);

            if(stk.isEmpty())
                stk.push(ch);

            else if(ch!=stk.peek())
                stk.push(ch);
            else
                stk.pop();

            ind++;    
        }

        String res="";
        for(char ch : stk){
            res = ch+res;
        }

        
        return res;
    }
}