class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<nums.length;i++){

            map.put(nums[i],i);
        }

        for(int arr[]:operations){
            int num1=arr[0];
            int num2=arr[1];

            int ind = map.get(num1);
            //System.out.println(ind);
            nums[ind]=num2;

            map.put(nums[ind],ind);
        }

        return nums;
    }
}