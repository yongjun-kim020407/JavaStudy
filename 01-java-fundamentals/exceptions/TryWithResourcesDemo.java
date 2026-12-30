import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates try-with-resources initialization, reverse close order, and
 * suppressed exceptions without depending on external libraries.
 */
public final class TryWithResourcesDemo {
    private TryWithResourcesDemo() { }

    private static final class RecordingResource implements AutoCloseable {
        private final String name;
        private final List<String> events;
        private final boolean failOnClose;

        private RecordingResource(String name, List<String> events, boolean failOnClose) {
            this.name = name;
            this.events = events;
            this.failOnClose = failOnClose;
            events.add("open:" + name);
        }

        @Override
        public void close() {
            events.add("close:" + name);
            if (failOnClose) {
                throw new IllegalStateException("close failed: " + name);
            }
        }
    }

    private static void verifyReverseCloseOrder() {
        List<String> events = new ArrayList<>();
        try (RecordingResource first = new RecordingResource("first", events, false);
             RecordingResource second = new RecordingResource("second", events, false)) {
            events.add("work");
        }

        List<String> expected = List.of(
                "open:first", "open:second", "work", "close:second", "close:first");
        if (!events.equals(expected)) {
            throw new AssertionError("Unexpected lifecycle order: " + events);
        }
    }

    private static void verifySuppressedException() {
        List<String> events = new ArrayList<>();
        try (RecordingResource resource = new RecordingResource("file", events, true)) {
            throw new IllegalArgumentException("work failed");
        } catch (IllegalArgumentException primary) {
            if (!"work failed".equals(primary.getMessage())) {
                throw new AssertionError("The body exception must remain primary", primary);
            }
            Throwable[] suppressed = primary.getSuppressed();
            if (suppressed.length != 1
                    || !"close failed: file".equals(suppressed[0].getMessage())) {
                throw new AssertionError("Close failure should be suppressed", primary);
            }
        }

        List<String> expected = List.of("open:file", "close:file");
        if (!events.equals(expected)) {
            throw new AssertionError("Unexpected resource events: " + events);
        }
    }

    private static void verifyCloseFailureWithoutBodyFailure() {
        try (RecordingResource ignored =
                     new RecordingResource("only-close", new ArrayList<>(), true)) {
            // No exception in the body: close() failure becomes the primary exception.
        } catch (IllegalStateException expected) {
            if (!"close failed: only-close".equals(expected.getMessage())) {
                throw new AssertionError("Unexpected close exception", expected);
            }
            return;
        }
        throw new AssertionError("Expected close() to throw");
    }

    public static void main(String[] args) {
        verifyReverseCloseOrder();
        verifySuppressedException();
        verifyCloseFailureWithoutBodyFailure();
        System.out.println("All try-with-resources checks passed.");
    }
}
