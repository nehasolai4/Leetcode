class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;

        int result=-1;
        
        long minDiff = Long.MAX_VALUE;
        long lastSum=0;
        for(int i=0;i<n;i++){
           lastSum+=nums[i];
        }

        long firstSum=0;
        for(int i=0;i<n;i++){
            firstSum+=nums[i];
            lastSum-=nums[i];

            long avg1 = firstSum/(i+1);
            long avg2=(i==(n-1))?0:(lastSum/(n-i-1));


            if(Math.abs(avg1-avg2)<minDiff){
                minDiff=Math.abs(avg1-avg2);
                result=i;
            }
        }

        return result;
    }
}