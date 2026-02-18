public class MyList<T> {

    private MyNode<T> head;
    private int size;

    public MyList() {
        this.head = null;
        this.size = 0;
    }

    public MyNode<T> getHead() {
        return head;
    }

    public int getSize() {
        return size;
    }

    public void setHead(MyNode<T> head) {
        this.head = head;
    }


    public void addFirst(MyNode<T> newNode) {
        newNode.next = head;
        head = newNode;
        size++;
    }

    public void addLast(MyNode<T> newNode) {
        newNode.next = null;             // WICHTIG!
        if (head == null) {
            head = newNode;
        } else {
            MyNode<T> current = head;
            while (current.next != null) current = current.next;
            current.next = newNode;
        }
        size++;
    }

    public MyNode<T> removeFirst() {
        if (head == null) {
            return null;
        }
        MyNode<T> removed = head;
        head = head.next;
        removed.next = null;  // sauber abkoppeln
        size--;
        return removed;
    }

    public MyNode<T> removeLast() {
        if (head == null) return null;

        if (head.next == null) {
            MyNode<T> removed = head;
            head = null;
            size--;
            return removed;
        }

        MyNode<T> prev = head;
        MyNode<T> curr = head.next;
        while (curr.next != null) {
            prev = curr;
            curr = curr.next;
        }
        prev.next = null;
        size--;
        return curr;
    }

    public static void main(String[] args) {

    }
}
