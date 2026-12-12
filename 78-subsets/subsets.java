class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        
        List<List<Integer>> result = new ArrayList<>();

        findSubsets(0,nums, new ArrayList<>(), result );

        return result;
    }

    public void findSubsets(int i, int nums[], List<Integer> subset,List<List<Integer>> result ){
        result.add(new ArrayList<>(subset));

        for(int start=i;start<nums.length;start++){
            subset.add(nums[start]);
            findSubsets(start+1,nums,subset,result);

            subset.remove(subset.size()-1);
        }


    }
}