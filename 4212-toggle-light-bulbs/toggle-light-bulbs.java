class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        HashMap<Integer,Integer> count = new HashMap<>();

        for(int i=0;i<bulbs.size();i++){
            
            int num = bulbs.get(i);
            if(count.containsKey(num)){
                count.put(num,count.get(num)+1);
            }
            else
                count.put(num,1);
        }

        ArrayList<Integer> result = new ArrayList<>();

        for(Map.Entry<Integer,Integer> entry:count.entrySet()){
            if(entry.getValue()%2!=0)
                result.add(entry.getKey());
        }
        Collections.sort(result);
        return result;
    }
}