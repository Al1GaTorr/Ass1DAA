package org.al1gatorr;

import org.al1gatorr.metrics.Metrics;
import org.al1gatorr.metrics.DepthTracker;
import org.al1gatorr.select.DeterministicSelect;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SelectTest {

    @Test
    public void testSelectKth() {
        int[] arr = {7, 2, 1, 6, 8, 5, 3, 4};
        int k = 3; // 4-й элемент (0-indexed)
        int[] sorted = Arrays.copyOf(arr, arr.length);
        Arrays.sort(sorted);
        int expected = sorted[k];

        Metrics metrics = new Metrics();
        DepthTracker depth = new DepthTracker();

        int result = DeterministicSelect.select(arr, k, metrics);

        assertEquals(expected, result);
    }
}