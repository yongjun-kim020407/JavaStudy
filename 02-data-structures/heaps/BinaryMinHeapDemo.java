import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Array-backed binary min-heap.
 * add/removeMin: O(log n), peek/size/isEmpty: O(1).
 */
public final class BinaryMinHeapDemo {
    private final List<Integer> heap = new ArrayList<>();

    public void add(int value) {
        heap.add(value);
        siftUp(heap.size() - 1);
    }

    public int peek() {
        ensureNotEmpty();
        return heap.get(0);
    }

    public int removeMin() {
        ensureNotEmpty();
        int minimum = heap.get(0);
        int last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            siftDown(0);
        }
        return minimum;
    }

    public int size() {
        return heap.size();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    private void siftUp(int child) {
        while (child > 0) {
            int parent = (child - 1) / 2;
            if (heap.get(parent) <= heap.get(child)) {
                return;
            }
            swap(parent, child);
            child = parent;
        }
    }

    private void siftDown(int parent) {
        int size = heap.size();
        while (true) {
            int left = parent * 2 + 1;
            if (left >= size) {
                return;
            }
            int right = left + 1;
            int smaller = right < size && heap.get(right) < heap.get(left)
                    ? right : left;
            if (heap.get(parent) <= heap.get(smaller)) {
                return;
            }
            swap(parent, smaller);
            parent = smaller;
        }
    }

    private void swap(int first, int second) {
        int value = heap.get(first);
        heap.set(first, heap.get(second));
        heap.set(second, value);
    }

    private void ensureNotEmpty() {
        if (isEmpty()) {
            throw new NoSuchElementException("heap is empty");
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
                    "expected " + type.getSimpleName());
            return;
        }
        throw new AssertionError("expected " + type.getSimpleName());
    }

    public static void main(String[] args) {
        BinaryMinHeapDemo heap = new BinaryMinHeapDemo();
        expectThrows(NoSuchElementException.class, heap::peek);
        expectThrows(NoSuchElementException.class, heap::removeMin);

        int[] values = {7, 2, 9, 1, 5, 2, -3};
        for (int value : values) {
            heap.add(value);
        }
        check(heap.size() == values.length, "size after inserts");
        check(heap.peek() == -3, "peek returns minimum without removing it");

        int[] expected = {-3, 1, 2, 2, 5, 7, 9};
        for (int value : expected) {
            check(heap.removeMin() == value, "ascending removal order");
        }
        check(heap.isEmpty(), "heap should be empty after removals");
        check(heap.size() == 0, "empty size should be zero");
        expectThrows(NoSuchElementException.class, heap::removeMin);

        heap.add(4);
        check(heap.removeMin() == 4, "single-element heap");
        System.out.println("All BinaryMinHeapDemo checks passed.");
    }
}
