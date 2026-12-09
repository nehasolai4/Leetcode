class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        
        int result[] = new int[temperatures.length];

        Deque<Integer> stk = new ArrayDeque<>();
        for(int i=0;i<result.length;i++){

            while(!stk.isEmpty() && temperatures[stk.peek()]<temperatures[i]){

                int prev = stk.pop();
                result[prev]=i-prev;
            }

            stk.push(i);
        }

        return result;
    }
}