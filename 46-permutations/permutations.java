class Solution {
    public List<List<Integer>> permute(int[] nums) {
        
        List<List<Integer>> result = new ArrayList<>();

        List<Integer> temp = new ArrayList<>();
        boolean used[] = new boolean[nums.length];

        Arrays.fill(used,false);

        findPermutations(nums,temp,used,result);

        return result;

    }

    public void findPermutations(int nums[],List<Integer> temp,boolean used[],List<List<Integer>> result){
        
        if(temp.size()==nums.length){
            result.add(new ArrayList<>(temp));
            return;
        }

        for(int i=0;i<nums.length;i++){

            if(!used[i]){
                temp.add(nums[i]);
                used[i]=true;

                findPermutations(nums,temp,used,result);

                temp.remove(temp.size()-1);
                used[i]=false;
            }
        }
    }
}