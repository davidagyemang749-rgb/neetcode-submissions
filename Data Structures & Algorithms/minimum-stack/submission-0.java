class MinStack {
    Stack<Integer> main;
    Stack<Integer> minStack;

    public MinStack() {
         this.main = new Stack<>();
         this.minStack = new Stack<>();
    }
    
    public void push(int val) {
        main.push(val);
        if(minStack.isEmpty() || val <= minStack.peek()) minStack.push(val);
    }
    
    public void pop() {
        if(main.peek().equals(minStack.peek())) {
            minStack.pop();
        }
        main.pop();
    }
    
    public int top() {
        return main.peek();
    }
    
    public int getMin() {
        return minStack.peek();
    }
}
