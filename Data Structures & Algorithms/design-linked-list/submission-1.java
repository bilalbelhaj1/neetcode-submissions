class MyLinkedList {
    ArrayList<Integer> values = new ArrayList<>();
    public MyLinkedList() {
    }
    
    public int get(int index) {
        if (index < 0 || index >= values.size()) return -1;
        return values.get(index);
    }
    
    public void addAtHead(int val) {
        values.add(0, val);
    }
    
    public void addAtTail(int val) {
        values.add(val);
    }
    
    public void addAtIndex(int index, int val) {
        if (index >= 0 && index <= values.size()) {
            values.add(index, val);
        }
    }
    
    public void deleteAtIndex(int index) {
        if (index >= 0 && index < values.size()) {
            values.remove(index);
        }
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */