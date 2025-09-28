package org.al1gatorr;


import org.al1gatorr.metrics.Metrics;
import org.al1gatorr.metrics.DepthTracker;
import org.al1gatorr.sort.MergeSort;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class MergeSortTest {

    @Test
    public void testMergeSortRandom() {
        int[] arr = {5, 3, 8, 4, 2, 7, 1, 6};
        int[] expected = Arrays.copyOf(arr, arr.length);
        Arrays.sort(expected);

        Metrics metrics = new Metrics();
        DepthTracker depth = new DepthTracker();

        MergeSort.sort(arr, metrics, depth);

        assertArrayEquals(expected, arr);
    }
}
