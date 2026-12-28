class MinStack {
    private List<Integer> list;
    private List<Integer> minList;

    public MinStack() {
        list = new ArrayList<>();
        minList = new ArrayList<>();
    }
    
    public void push(int value) {
        list.add(value);

        if(minList.isEmpty() || value <= minList.get(minList.size() - 1)) {
            minList.add(value);
        }
    }
    
    public void pop() {
        int removed = list.remove(list.size() - 1);
        if (removed == minList.get(minList.size() - 1)) {
            minList.remove(minList.size() - 1);
        }
    }
    
    public int top() {
        return list.get(list.size() - 1);
    }
    
    public int getMin() {
        return minList.get(minList.size() - 1);
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */