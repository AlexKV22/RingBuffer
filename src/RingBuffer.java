import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;

public class RingBuffer <T> {
    private final int capacity;
    private final  AtomicInteger size = new AtomicInteger(0);
    private final AtomicInteger indexArray = new AtomicInteger(0);
    private final AtomicReferenceArray<T> array;
    private boolean closed = false;
    private final Object lock = new Object();
    private final Object lock2 = new Object();

    public RingBuffer(int capacity) {
        this.capacity = capacity;
        this.array = new AtomicReferenceArray<>(capacity);
    }

    public void add(T object) {
            checkClosed();
            int andUpdate = indexArray.getAndUpdate(i -> (i + 1) % capacity);
            if (array.get(andUpdate) == null) {
                size.incrementAndGet();
            }
            array.set(andUpdate, object);
    }

    public void add(T object, int index) {
            checkClosed();
            if (array.get(index) == null) {
                size.incrementAndGet();
            }
            array.set(index % capacity, object);
    }

    public T get(int index) {
        checkClosed();
        if (index >= capacity) {
            int pos = index % capacity;
            return array.get(pos);
        }
        return array.get(index);
    }

    public T get(T object) {
        checkClosed();
        for (int i = 0; i < array.length(); i++) {
            T value = array.get(i);
            if (value != null && value.equals(object)) {
                return value;
            }
        }
        return null;
    }

    public int size() {
        return size.get();
    }

    public boolean isFull() {
        return size.get() == capacity;
    }

    public boolean isEmpty() {
        return size.get() == 0;
    }

    public void close() {
        closed = true;
    }

    private void checkClosed() {
        if (closed) {
            throw new IllegalStateException("RingBuffer is closed");
        }
    }

    @Override
    public String toString() {
        return "RingBuffer{" +
                "capacity=" + capacity +
                ", size=" + size +
                ", indexArray=" + indexArray +
                ", array=" + array +
                '}';
    }
}
