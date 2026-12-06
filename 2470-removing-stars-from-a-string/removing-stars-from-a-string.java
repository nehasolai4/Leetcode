class Solution {
    public String removeStars(String s) {
        ArrayDeque<Character> stk = new ArrayDeque<>();

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(ch!='*')
                stk.push(ch);
            else{
                stk.pop();
            }
        }

        StringBuilder res = new StringBuilder();

        while(!stk.isEmpty()){
            res.append(stk.removeLast());
        }

        return res.toString();
    }
}