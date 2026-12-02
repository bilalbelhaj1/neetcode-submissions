class LinkedList {
    class Node {
        int value;
        Node next;
        public Node(int val) {
            this.value = val;
            this.next = null;
        }
    }
    private Node head;
    private Node tail;
    int size;

    public LinkedList() {
        this.size = 0;
        this.head = null;
        this.tail = null;
    }

    public int get(int index) {
        if (index < 0 || index >= this.size) return -1;
        if  (index == 0) return this.head.value;
        int m = 0;
        Node current = this.head;
        while(m < index && current != null) {
            m++;
            current = current.next;
        }
        if (current == null) return -1;
        return current.value;
    }

    public void insertHead(int val) {
        Node node = new Node(val);
        node.next = this.head;
        this.head = node;
        if (this.tail == null) {
            this.tail = node;
        }
        this.size++;
    }

    public void insertTail(int val) {
        if (this.head == null) {
            this.insertHead(val);
            return;
        } else {
            Node node = new Node(val);
            this.tail.next = node;
            this.tail  = node;
        }
        this.size++;
    }

    public boolean remove(int index) {
        if (index < 0 || index >= size)  return false;
        int m = 0;
        Node current = this.head;
        if (index  == 0)  {
            this.head = this.head.next;
            if (this.head == null) {
                this.tail = null;
            }
            this.size--;
            return true;
        }

        while(m < index - 1 && current != null ) {
            m++;
            current =  current.next;
        }

        if (current == null) return false;
        if(current.next == tail) {
            tail = current;
        }
        current.next = current.next.next;
        this.size--;
        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> arr = new ArrayList();
        Node current = this.head;
        while(current != null) {
            arr.add(current.value);
            current = current.next;
        }
        return arr;
    }
}
