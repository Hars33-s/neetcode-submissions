class MinStack {
    ArrayList<Integer> list;
    int inde=-1;
    
    public MinStack() {
       list=new ArrayList<>(); 
    }
    
    public void push(int val) {
        list.add(val);
        inde++;

    }
    
    public void pop() {
        if(inde==-1) return;
        list.remove(inde);
        inde-=1;
    }
    
    public int top() {
        if(inde ==-1) return -1;
        return list.get(inde);
        
    }
    
    public int getMin() {
        int min=Integer.MAX_VALUE;
        for(int i=0;i<=inde;i++){
            min=Math.min(min,list.get(i));
        }
        return min;
    }
}
