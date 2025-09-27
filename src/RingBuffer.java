import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;

public class RingBuffer <T> {
    private final int capacity;
    private final AtomicInteger indexArray = new AtomicInteger(0);
    private final AtomicReferenceArray<T> array;

    public RingBuffer(int capacity) {
        this.capacity = capacity;
        this.array = new AtomicReferenceArray<>(capacity);
    }

    public void add(T object) {
        int andUpdate = indexArray.getAndUpdate(i -> (i + 1) % capacity);
        array.set(andUpdate, object);
    }

    public void add(T object, int index) {
        array.set(index % capacity, object);
    }

    public T get(int index) {
        if (index >= capacity) {
            int pos = index % capacity;
            return array.get(pos);
        }
        return array.get(index);
    }

    public T get(T object) {
        for (int i = 0; i < array.length(); i++) {
            T value = array.get(i);
            if (value != null && value.equals(object)) {
                return value;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "RingBuffer{" +
                "capacity=" + capacity +
                ", indexArray=" + indexArray +
                ", array=" + array +
                '}';
    }
}
