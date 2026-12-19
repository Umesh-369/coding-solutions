class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);
        int n=deck.length;
        ArrayDeque<Integer> q=new ArrayDeque<>();
        for(int i=0;i<n;i++)q.offerLast(i);
        int[] res=new int[n];

     for(int i=0;i<n;i++){
      int card=deck[i];
         if(!q.isEmpty()){
          int ind=q.pollFirst();
          res[ind]=card;
           }

         if(!q.isEmpty()){
            int in=q.pollFirst();
            q.offerLast(in);
         }
     }
     return res;


    }
}