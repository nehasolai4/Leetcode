class Solution {
    public String decodeString(String s) {
        
        Deque<String> stk = new ArrayDeque<>();

        for(int i=0;i<s.length();i++){

            char ch = s.charAt(i);
            
            if(ch!=']'){

                if(Character.isDigit(ch)){
                    String num="";
                    while(i<s.length() && Character.isDigit(s.charAt(i))){
                        num+=s.charAt(i);
                        i++;
                    }
                    stk.push(num);
                    i--;
                }
                else
                    stk.push(String.valueOf(ch));
            }
            else{
                String sub1="";
                while(!stk.peek().equals("[")){
                    sub1=stk.pop()+sub1;
                }
                stk.pop();
                int num=Integer.parseInt(stk.pop());
                StringBuilder sub2= new StringBuilder();
                for(int j=0;j<num;j++){
                    sub2.append(sub1);
                }
                stk.push(sub2.toString());
            }
        }

        StringBuilder res= new StringBuilder();
        while(!stk.isEmpty()){
            res.append(stk.removeLast());
        }
        return res.toString();
    }
}