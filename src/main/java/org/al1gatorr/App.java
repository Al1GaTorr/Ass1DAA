package org.al1gatorr;

import org.al1gatorr.metrics.Metrics;
import org.al1gatorr.metrics.DepthTracker;
import org.al1gatorr.sort.MergeSort;
import org.al1gatorr.sort.QuickSort;
import org.al1gatorr.select.DeterministicSelect;
import org.al1gatorr.closest.ClosestPair;
import org.al1gatorr.closest.Point;

import java.util.Random;

public class App {
    public static void main(String[] args) {
        Random rand = new Random();

        // ==== MergeSort ====
        int[] arr1 = rand.ints(10000, 0, 1_000_000).toArray();
        Metrics m1 = new Metrics();
        DepthTracker d1 = new DepthTracker();

        m1.start();
        MergeSort.sort(arr1, m1, d1);
        m1.stop();

        System.out.println("MergeSort: time=" + m1.getTime() +
                " ns, depth=" + d1.getMaxDepth() +
                ", comparisons=" + m1.getComparisons());

        // ==== QuickSort ====
        int[] arr2 = rand.ints(10000, 0, 1_000_000).toArray();
        Metrics m2 = new Metrics();
        DepthTracker d2 = new DepthTracker();

        m2.start();
        QuickSort.sort(arr2, m2, d2);
        m2.stop();

        System.out.println("QuickSort: time=" + m2.getTime() +
                " ns, depth=" + d2.getMaxDepth() +
                ", comparisons=" + m2.getComparisons());

        // ==== Deterministic Select ====
        int[] arr3 = rand.ints(10000, 0, 1_000_000).toArray();
        int k = rand.nextInt(arr3.length);
        Metrics m3 = new Metrics();
        DepthTracker d3 = new DepthTracker();

        m3.start();
        int kth = DeterministicSelect.select(arr3, k, m3, d3);
        m3.stop();

        System.out.println("Select: k=" + k + ", value=" + kth +
                ", time=" + m3.getTime() +
                " ns, depth=" + d3.getMaxDepth());

        // ==== Closest Pair ====
        Point[] points = new Point[10000];
        for (int i = 0; i < points.length; i++) {
            points[i] = new Point(rand.nextDouble() * 1000, rand.nextDouble() * 1000);
        }

        Metrics m4 = new Metrics();
        DepthTracker d4 = new DepthTracker();

        m4.start();
        double minDist = ClosestPair.findClosest(points, m4, d4);
        m4.stop();

        System.out.println("ClosestPair: minDist=" + minDist +
                ", time=" + m4.getTime() +
                " ns, depth=" + d4.getMaxDepth() +
                ", comparisons=" + m4.getComparisons());
    }
}
