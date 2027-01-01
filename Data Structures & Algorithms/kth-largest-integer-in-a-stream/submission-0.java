class KthLargest {
    Queue<Integer> q;
    int d;
    int[] list;

    public KthLargest(int k, int[] nums) {
        q=new PriorityQueue<>(Collections.reverseOrder());
        for(int i:nums) q.add(i);
        d=k;
        list=new int[k];
    }
    
    public int add(int val) {
        q.add(val);
        for(int i=0;i<d;i++){
            list[i]=q.poll();
        }
        int c=list[d-1];
        for(int i=0;i<d;i++){
            q.add(list[i]);
        }
        return c;
        

        
    }
}
