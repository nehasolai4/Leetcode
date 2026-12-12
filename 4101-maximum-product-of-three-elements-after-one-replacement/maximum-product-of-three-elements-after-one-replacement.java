class Solution {
    public long maxProduct(int[] nums) {
        
        for(int i=0;i<nums.length;i++){

            nums[i]=Math.abs(nums[i]);    
        }


        Arrays.sort(nums);

        int h1 = nums[nums.length-1];
        int h2 = nums[nums.length-2];

        //System.out.println(h1);
        //System.out.println(h2);

        long result = h1*(long)h2*((long)Math.pow(10,5));

       return result;
    }
}