package org.al1gatorr;

import org.al1gatorr.metrics.Metrics;
import org.al1gatorr.metrics.DepthTracker;
import org.al1gatorr.closest.Point;
import org.al1gatorr.closest.ClosestPair;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClosestPairTest {

    @Test
    public void testClosestPair() {
        Point[] points = {
                new Point(2, 3),
                new Point(12, 30),
                new Point(40, 50),
                new Point(5, 1),
                new Point(12, 10),
                new Point(3, 4)
        };

        Metrics metrics = new Metrics();
        DepthTracker depth = new DepthTracker();

        double result = ClosestPair.findClosest(points, metrics, depth);

        // точное расстояние между (2,3) и (3,4) = sqrt(2)
        assertEquals(Math.sqrt(2), result, 1e-6);
    }
}