class MinStack {
    ArrayList<Integer> list;
    Stack<Integer> mini=new Stack<>();
    int inde=-1;
    
    public MinStack() {
       list=new ArrayList<>(); 
    }
    
    public void push(int val) {
        list.add(val);
        inde++;
        if(mini.isEmpty()) mini.push(val);
        else{
            mini.push(Math.min(mini.peek(),val));
        }

    }
    
    public void pop() {
        if(inde==-1) return;
        list.remove(inde);
        inde-=1;
        mini.pop();
    }
    
    public int top() {
        if(inde ==-1) return -1;
        return list.get(inde);
        
    }
    
    public int getMin() {
        return mini.peek();
    }
}
