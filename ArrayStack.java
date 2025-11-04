@SuppressWarnings("unchecked")
public class ArrayStack<T> {
    private Object[] data;
    private int size;

    public ArrayStack() { this(16); }
    public ArrayStack(int capacity) {
        if (capacity < 1) capacity = 16;
        data = new Object[capacity];
        size = 0;
    }

    public void push(T v) {
        if (size == data.length) {
            Object[] nd = new Object[data.length * 2];
            for (int i = 0; i < size; i++) nd[i] = data[i];
            data = nd;
        }
        data[size++] = v;
    }

    public T pop() {
        if (isEmpty()) return null;
        T val = (T) data[--size];
        data[size] = null;
        return val;
    }

    public T peek() {
        if (isEmpty()) return null;
        return (T) data[size - 1];
    }

    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }

    public Object[] toArray() {
        Object[] arr = new Object[size];
        for (int i = 0; i < size; i++) arr[i] = data[i];
        return arr;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[]";
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) sb.append(" -> ");
            sb.append(data[i].toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
