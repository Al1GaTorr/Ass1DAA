package org.al1gatorr.sort;

import org.al1gatorr.metrics.Metrics;
import org.al1gatorr.metrics.DepthTracker;
import java.util.Random;

public class QuickSort {
    private static final Random rand = new Random();

    public static void sort(int[] arr, Metrics metrics, DepthTracker depth) {
        shuffle(arr);
        quickSort(arr, 0, arr.length - 1, metrics, depth);
    }

    private static void quickSort(int[] arr, int left, int right, Metrics metrics, DepthTracker depth) {
        while (left < right) {
            depth.enter();
            int pivotIndex = partition(arr, left, right, metrics);
            if (pivotIndex - left < right - pivotIndex) {
                quickSort(arr, left, pivotIndex - 1, metrics, depth);
                left = pivotIndex + 1;
            } else {
                quickSort(arr, pivotIndex + 1, right, metrics, depth);
                right = pivotIndex - 1;
            }
            depth.exit();
        }
    }

    private static int partition(int[] arr, int left, int right, Metrics metrics) {
        int pivot = arr[right];
        int i = left - 1;
        for (int j = left; j < right; j++) {
            metrics.incrementComparisons();
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
                metrics.incrementAllocations(2);
            }
        }
        swap(arr, i + 1, right);
        metrics.incrementAllocations(2);
        return i + 1;
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    private static void shuffle(int[] arr) {
        for (int i = arr.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            swap(arr, i, j);
        }
    }
}