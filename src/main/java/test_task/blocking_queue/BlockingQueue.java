package test_task.blocking_queue;


public class BlockingQueue<T> {

    private final Object[] items;
    private final int capacity;
    private int head;
    private int tail;
    private int count;

    public BlockingQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Размер очереди должен быть больше 0");
        }
        this.capacity = capacity;
        this.items = new Object[capacity];
    }

    public synchronized void enqueue(T item) throws InterruptedException {
        while (count == capacity) {
            wait();
        }

        items[tail] = item;
        tail = (tail + 1) % capacity;
        count++;
        notifyAll();
    }

    @SuppressWarnings("unchecked")
    public synchronized T dequeue() throws InterruptedException {
        while (count == 0) {
            wait();
        }

        T item = (T) items[head];
        items[head] = null;
        head = (head + 1) % capacity;
        count--;
        notifyAll();
        return item;
    }

    public synchronized int size() {
        return count;
    }
}
