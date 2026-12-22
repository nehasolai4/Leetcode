class Solution {
    public int minDeletion(String s, int k) {
            HashSet<Character> set = new HashSet<>();

            int arr[] = new int[26];
            for(char ch : s.toCharArray()){
                arr[ch-'a']++;
            }

            List<Integer> lst = new ArrayList<>();
            for(int x:arr){
                if(x>0)
                    lst.add(x);
            }


            Collections.sort(lst);

            for(char ch : s.toCharArray()){
                set.add(ch);
            }

            if(set.size()-k<0)
                return 0;

            int sum=0;

            for(int i=0;i<set.size()-k;i++){
                sum+=lst.get(i);
            }
            return sum;

    }
}