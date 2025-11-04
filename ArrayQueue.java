@SuppressWarnings("unchecked")
public class ArrayQueue<T> {
    private Object[] data;
    private int head; 
    private int tail; 
    private int size;

    public ArrayQueue() { this(16); }
    public ArrayQueue(int capacity) {
        if (capacity < 1) capacity = 16;
        data = new Object[capacity];
        head = 0;
        tail = 0;
        size = 0;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    private void ensureCapacity() {
        if (size < data.length) return;
        int newCap = data.length * 2;
        Object[] nd = new Object[newCap];
        for (int i = 0; i < size; i++) {
            nd[i] = data[(head + i) % data.length];
        }
        data = nd;
        head = 0;
        tail = size;
    }

    public void enqueue(T value) {
        ensureCapacity();
        data[tail] = value;
        tail = (tail + 1) % data.length;
        size++;
    }

    public void enqueueFront(T value) {
        ensureCapacity();
        head = (head - 1 + data.length) % data.length;
        data[head] = value;
        size++;
    }

    public T dequeue() {
        if (isEmpty()) return null;
        T val = (T) data[head];
        data[head] = null;
        head = (head + 1) % data.length;
        size--;
        return val;
    }

    public T peek() {
        if (isEmpty()) return null;
        return (T) data[head];
    }

    public Object[] toArray() {
        Object[] arr = new Object[size];
        for (int i = 0; i < size; i++) {
            arr[i] = data[(head + i) % data.length];
        }
        return arr;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[]";
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) sb.append(" -> ");
            sb.append(data[(head + i) % data.length].toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
