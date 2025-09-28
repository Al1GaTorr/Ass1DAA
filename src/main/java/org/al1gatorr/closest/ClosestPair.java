package org.al1gatorr.closest;


import org.al1gatorr.metrics.Metrics;
import org.al1gatorr.metrics.DepthTracker;

import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {

    public static double findClosest(Point[] points, Metrics metrics, DepthTracker depth) {
        Point[] px = Arrays.copyOf(points, points.length);
        Point[] py = Arrays.copyOf(points, points.length);

        Arrays.sort(px, Comparator.comparingDouble(p -> p.x)); // сортировка по X
        Arrays.sort(py, Comparator.comparingDouble(p -> p.y)); // сортировка по Y

        return closest(px, py, 0, points.length - 1, metrics, depth);
    }

    private static double closest(Point[] px, Point[] py, int left, int right, Metrics metrics, DepthTracker depth) {
        depth.enter();

        int n = right - left + 1;
        if (n <= 3) { // базовый случай O(n^2)
            double minDist = Double.POSITIVE_INFINITY;
            for (int i = left; i <= right; i++) {
                for (int j = i + 1; j <= right; j++) {
                    minDist = Math.min(minDist, distance(px[i], px[j], metrics));
                }
            }
            depth.exit();
            return minDist;
        }

        int mid = left + (right - left) / 2;
        Point midPoint = px[mid];

        // Разделяем py на левый и правый массивы
        Point[] pyl = new Point[mid - left + 1];
        Point[] pyr = new Point[right - mid];
        int li = 0, ri = 0;
        for (Point p : py) {
            if (p.x <= midPoint.x) pyl[li++] = p;
            else pyr[ri++] = p;
        }

        double dl = closest(px, pyl, left, mid, metrics, depth);
        double dr = closest(px, pyr, mid + 1, right, metrics, depth);
        double d = Math.min(dl, dr);

        // Создаём "strip" для точек близких к разделяющей линии
        Point[] strip = new Point[n];
        int stripCount = 0;
        for (Point p : py) {
            if (Math.abs(p.x - midPoint.x) < d) {
                strip[stripCount++] = p;
            }
        }

        double minStrip = stripClosest(strip, stripCount, d, metrics);
        depth.exit();
        return Math.min(d, minStrip);
    }

    // Проверка соседей в strip (7–8 точек достаточно)
    private static double stripClosest(Point[] strip, int size, double d, Metrics metrics) {
        double min = d;
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size && (strip[j].y - strip[i].y) < min; j++) {
                min = Math.min(min, distance(strip[i], strip[j], metrics));
            }
        }
        return min;
    }

    private static double distance(Point a, Point b, Metrics metrics) {
        metrics.incrementComparisons();
        metrics.incrementAllocations(1); // если считать создание переменной
        double dx = a.x - b.x;
        double dy = a.y - b.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}