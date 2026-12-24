class Solution {
    public int bulbSwitch(int n) {
        
    
        int res=0;
        for(int i=1;i<=n;i++){
            int sqrt = (int)Math.sqrt(i);
            if(sqrt*sqrt==i)
                res++;
        }
        return res;        
    }
}