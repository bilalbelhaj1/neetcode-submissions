class LinkedList {
    ArrayList<Integer> linkedList = new ArrayList<>();
    int size;
    public LinkedList() {
        this.size = 0;
    }

    public int get(int index) {
        if (index < 0 || index >= this.size) {
            return -1;
        }
        return linkedList.get(index);
    }

    public void insertHead(int val) {
        if(this.size == 0) {
            linkedList.add(val);
        } else {
            ArrayList<Integer> a = new ArrayList();
            a.add(val);
            for (int i = 0; i < this.size; i++) {
                a.add(linkedList.get(i));
            }
            this.linkedList =  a;
        }
        this.size++;
    }

    public void insertTail(int val) {
        linkedList.add(val);
        this.size++;
    }

    public boolean remove(int index) {
        if (index < 0  || index >= this.size) return false;
        linkedList.remove(index);
        this.size--;
        return true;
    }

    public ArrayList<Integer> getValues() {
        return linkedList;
    }
}
