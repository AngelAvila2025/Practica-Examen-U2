public class SinglyLinkedList<T> {
    private static class Node<E> {
        E value;
        Node<E> next;
        Node(E v) { value = v; next = null; }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public SinglyLinkedList() {
        head = tail = null;
        size = 0;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void addLast(T v) {
        Node<T> n = new Node<>(v);
        if (isEmpty()) {
            head = tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
    }

    public T removeLast() {
        if (isEmpty()) return null;
        if (head == tail) {
            T val = head.value;
            head = tail = null;
            size = 0;
            return val;
        }
        Node<T> cur = head;
        while (cur.next != tail) {
            cur = cur.next;
        }
        T val = tail.value;
        tail = cur;
        tail.next = null;
        size--;
        return val;
    }

    public Object[] toArray() {
        Object[] arr = new Object[size];
        Node<T> cur = head;
        int i = 0;
        while (cur != null) {
            arr[i++] = cur.value;
            cur = cur.next;
        }
        return arr;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[]";
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Node<T> cur = head;
        boolean first = true;
        while (cur != null) {
            if (!first) sb.append(" -> ");
            sb.append(cur.value.toString());
            first = false;
            cur = cur.next;
        }
        sb.append("]");
        return sb.toString();
    }
}
