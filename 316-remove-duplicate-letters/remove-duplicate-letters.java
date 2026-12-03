class Solution {
    public String removeDuplicateLetters(String s) {
        
        int l[] = new int[26];
        boolean vis[] = new boolean[26];

        for(int i=0;i<s.length();i++){
            l[s.charAt(i)-'a']=i;
        }

        Deque<Character> stk = new ArrayDeque<>();

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            int ind = ch-'a';

            if(vis[ind])
                continue;

            while(!stk.isEmpty() && stk.peek()>ch && l[stk.peek()-'a']>i){

                char rem = stk.pop();
                vis[rem-'a']=false;
            }

            stk.push(ch);
            vis[ind]=true;
        }

        StringBuilder res = new StringBuilder();

        while(!stk.isEmpty()){
            res.append(stk.removeLast());
        }

        return res.toString();

    }
}