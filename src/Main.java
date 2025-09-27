public class Main {
    public static void main(String[] args) {
        RingBuffer<Integer> ringBuffer = new RingBuffer<>(5);
        ringBuffer.add(1);
        ringBuffer.add(100, 1);
        ringBuffer.add(7);
        System.out.println(ringBuffer);
    }
}