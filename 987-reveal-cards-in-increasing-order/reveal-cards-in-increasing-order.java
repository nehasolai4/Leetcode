class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        
        Arrays.sort(deck);

        Deque<Integer> q = new ArrayDeque<>();

        for(int i=deck.length-1;i>=0;i--){

            if(!q.isEmpty()){
                q.addFirst(q.removeLast());
            }

            q.addFirst(deck[i]);
        }

        int res[]=new int[deck.length];

        for(int i=0;i<deck.length;i++){
            res[i]=q.removeFirst();
        }

        return res;
    }
}