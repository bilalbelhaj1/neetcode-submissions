class MinStack {
    static int MAX = 1000000;
    private int[] data;
    private int[] min;
    private int size;
    private int top;
    public MinStack() {
        this.data = new int[MAX];
        this.min = new int[MAX];
        this.size = 0;
        this.top = 0;
    }
    
    public void push(int val) {
        this.data[this.top] = val;
        if (this.top == 0) {
            this.min[top] = val;
        } else {
            if (val < this.min[top-1]) {
                this.min[this.top] = val;
            } else {
                this.min[this.top] = this.min[this.top-1];
            }
        }
        this.top++;
        this.size++;
    }
    
    public void pop() {
        this.top--;
        this.size--;
    }
    
    public int top() {
        return this.data[this.top-1];
    }
    
    public int getMin() {
        return this.min[this.top-1];
    }
}
