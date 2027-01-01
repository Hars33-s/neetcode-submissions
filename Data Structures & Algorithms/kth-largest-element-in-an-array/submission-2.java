class Solution {
    public int findKthLargest(int[] nums, int k) {
        Queue<Integer> q=new PriorityQueue<>(k);
        for(int i:nums){
            if(q.size() < k) q.add(i);
        
        else {
            if(q.peek()< i ){
            q.poll();
            q.add(i);}
        }}
        
        return q.peek();
    }
}
