class Solution {
    public int lastStoneWeight(int[] stones) {
        if(stones.length == 0) return 0;
        if(stones.length ==1) return stones[0];
      Queue<Integer> q=new PriorityQueue<>(Collections.reverseOrder());
      for(int i:stones) q.add(i);
      int n=q.size();
      while(n>1) {
        int a=q.poll();
        int b=q.poll();
        if(a!=b) q.add(Math.abs(a-b));
        n=q.size(); 
      } 
      if(q.size()==0) return 0;
      return q.poll();
    }
}
