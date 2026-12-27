import java.util.Arrays;

/**
 * Stable merge sort that also counts strict inversions.
 *
 * An inversion is a pair (i, j) where i < j and values[i] > values[j].
 * The input array is sorted in place. The count uses long because the
 * maximum number of inversions can exceed Integer.MAX_VALUE.
 *
 * Run:
 *   javac MergeSortInversionCount.java
 *   java MergeSortInversionCount
 */
public class MergeSortInversionCount {

    public static long sortAndCount(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("values must not be null");
        }
        int[] buffer = new int[values.length];
        return mergeSort(values, buffer, 0, values.length);
    }

    // Sorts the half-open range [left, right) and returns its inversion count.
    private static long mergeSort(int[] values, int[] buffer, int left, int right) {
        if (right - left <= 1) {
            return 0L;
        }

        int mid = left + (right - left) / 2;
        long count = mergeSort(values, buffer, left, mid);
        count += mergeSort(values, buffer, mid, right);
        count += merge(values, buffer, left, mid, right);
        return count;
    }

    private static long merge(
            int[] values, int[] buffer, int left, int mid, int right) {
        int i = left;
        int j = mid;
        int write = left;
        long count = 0L;

        while (i < mid && j < right) {
            // Taking the left value on equality keeps the merge stable.
            if (values[i] <= values[j]) {
                buffer[write++] = values[i++];
            } else {
                buffer[write++] = values[j++];
                // Every remaining left-half value is greater than values[j].
                count += mid - i;
            }
        }

        while (i < mid) {
            buffer[write++] = values[i++];
        }
        while (j < right) {
            buffer[write++] = values[j++];
        }
        System.arraycopy(buffer, left, values, left, right - left);
        return count;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void checkCase(
            int[] input, int[] expectedSorted, long expectedInversions) {
        long actual = sortAndCount(input);
        check(Arrays.equals(input, expectedSorted),
                "sorted result mismatch: " + Arrays.toString(input));
        check(actual == expectedInversions,
                "expected " + expectedInversions + " inversions, got " + actual);
    }

    public static void main(String[] args) {
        checkCase(new int[] {2, 4, 1, 3, 5}, new int[] {1, 2, 3, 4, 5}, 3L);
        checkCase(new int[] {4, 3, 2, 1}, new int[] {1, 2, 3, 4}, 6L);
        checkCase(new int[] {2, 2, 1}, new int[] {1, 2, 2}, 2L);
        checkCase(new int[] {-3, 0, -1, 2}, new int[] {-3, -1, 0, 2}, 1L);
        checkCase(new int[] {}, new int[] {}, 0L);
        checkCase(new int[] {7}, new int[] {7}, 0L);
        checkCase(new int[] {1, 2, 3, 4}, new int[] {1, 2, 3, 4}, 0L);

        boolean nullRejected = false;
        try {
            sortAndCount(null);
        } catch (IllegalArgumentException expected) {
            nullRejected = true;
        }
        check(nullRejected, "null input must be rejected");

        System.out.println("All MergeSortInversionCount checks passed.");
    }
}
