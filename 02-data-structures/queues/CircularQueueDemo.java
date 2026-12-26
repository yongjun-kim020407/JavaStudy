import java.util.NoSuchElementException;

/**
 * A fixed-capacity circular queue backed by an array.
 *
 * <p>enqueue/dequeue/peek are O(1). The front index and size are enough
 * to distinguish empty from full, so no array slot is wasted.</p>
 *
 * <p>Null elements are rejected so that peek/dequeue results are unambiguous.</p>
 */
public final class CircularQueueDemo {
    private final Integer[] elements;
    private int front;
    private int size;

    public CircularQueueDemo(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        this.elements = new Integer[capacity];
    }

    public void enqueue(Integer value) {
        if (value == null) {
            throw new IllegalArgumentException("null elements are not supported");
        }
        if (isFull()) {
            throw new IllegalStateException("queue is full");
        }

        int rear = (front + size) % elements.length;
        elements[rear] = value;
        size++;
    }

    public Integer dequeue() {
        ensureNotEmpty();
        Integer value = elements[front];
        elements[front] = null;
        front = (front + 1) % elements.length;
        size--;
        return value;
    }

    public Integer peek() {
        ensureNotEmpty();
        return elements[front];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == elements.length;
    }

    private void ensureNotEmpty() {
        if (isEmpty()) {
            throw new NoSuchElementException("queue is empty");
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void expectThrows(Class<? extends RuntimeException> type,
                                     Runnable action) {
        try {
            action.run();
        } catch (RuntimeException exception) {
            check(type.isInstance(exception),
                    "expected " + type.getSimpleName() + " but got "
                            + exception.getClass().getSimpleName());
            return;
        }
        throw new AssertionError("expected " + type.getSimpleName());
    }

    public static void main(String[] args) {
        CircularQueueDemo queue = new CircularQueueDemo(3);

        check(queue.isEmpty(), "new queue should be empty");
        expectThrows(NoSuchElementException.class, queue::peek);
        expectThrows(NoSuchElementException.class, queue::dequeue);

        queue.enqueue(10);
        queue.enqueue(20);
        check(queue.peek() == 10, "peek should return the front element");
        check(queue.size() == 2, "size should be two");

        check(queue.dequeue() == 10, "dequeue should follow FIFO order");
        queue.enqueue(30);
        queue.enqueue(40); // rear wraps around to the beginning of the array
        check(queue.isFull(), "queue should be full");
        expectThrows(IllegalStateException.class, () -> queue.enqueue(50));

        check(queue.dequeue() == 20, "second item should be 20");
        check(queue.dequeue() == 30, "third item should be 30");
        check(queue.dequeue() == 40, "wrapped item should be 40");
        check(queue.isEmpty(), "queue should be empty after removing all items");
        check(queue.size() == 0, "empty queue size should be zero");

        expectThrows(IllegalArgumentException.class, () -> queue.enqueue(null));
        expectThrows(IllegalArgumentException.class, () -> new CircularQueueDemo(0));

        System.out.println("All CircularQueueDemo checks passed.");
    }
}
