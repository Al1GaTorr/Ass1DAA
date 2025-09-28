package org.al1gatorr;

import org.al1gatorr.metrics.Metrics;
import org.al1gatorr.metrics.DepthTracker;
import org.al1gatorr.sort.QuickSort;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class QuickSortTest {

    @Test
    public void testQuickSortRandom() {
        int[] arr = {9, 4, 1, 7, 3, 6, 8, 2, 5};
        int[] expected = Arrays.copyOf(arr, arr.length);
        Arrays.sort(expected);

        Metrics metrics = new Metrics();
        DepthTracker depth = new DepthTracker();

        QuickSort.sort(arr, metrics, depth);

        assertArrayEquals(expected, arr);
    }
}
