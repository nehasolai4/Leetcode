class Solution {
    public int bulbSwitch(int n) {
        
        if(n==1)
            return 1;
        
        if(n==0)
            return 0;

        int res=0;
        for(int i=1;i<=n;i++){
            int sqrt = (int)Math.sqrt(i);
            if(sqrt*sqrt==i)
                res++;
        }
        return res;        
    }
}