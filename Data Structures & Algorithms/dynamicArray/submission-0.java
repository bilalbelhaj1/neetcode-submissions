class DynamicArray {
    private int capacity;
    private int size;
    private int[] data;
    public DynamicArray(int capacity) {
        this.capacity = capacity;
        data = new int[capacity];
    }

    public int get(int i) {
        return this.data[i];
    }

    public void set(int i, int n) {
        this.data[i] = n;
    }

    public void pushback(int n) {
        if (this.size == this.capacity) {
            resize();
        }
        this.data[this.size] = n;
        this.size += 1;
    }

    public int popback() {
        this.size -= 1;
        return this.data[this.size];
    }

    private void resize() {
        this.capacity *= 2;
        int[] newArray = new int[this.capacity];
        for (int i = 0; i < this.size; i++) {
            newArray[i] = this.data[i];
        }  
        this.data = newArray;
    }

    public int getSize() {
        return this.size;
    }

    public int getCapacity() {
        return this.capacity;
    }
}
