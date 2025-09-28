package org.al1gatorr.sort;

import org.al1gatorr.metrics.Metrics;
import org.al1gatorr.metrics.DepthTracker;

public class MergeSort {
    private static final int INSERTION_CUTOFF = 16;

    public static void sort(int[] arr, Metrics metrics, DepthTracker depth) {
        int[] aux = new int[arr.length];
        mergeSort(arr, aux, 0, arr.length - 1, metrics, depth);
    }

    private static void mergeSort(int[] arr, int[] aux, int left, int right, Metrics metrics, DepthTracker depth) {
        depth.enter();
        if (right - left + 1 <= INSERTION_CUTOFF) {
            insertionSort(arr, left, right, metrics);
            depth.exit();
            return;
        }

        int mid = left + (right - left) / 2;
        mergeSort(arr, aux, left, mid, metrics, depth);
        mergeSort(arr, aux, mid + 1, right, metrics, depth);
        merge(arr, aux, left, mid, right, metrics);
        depth.exit();
    }

    private static void merge(int[] arr, int[] aux, int left, int mid, int right, Metrics metrics) {
        System.arraycopy(arr, left, aux, left, right - left + 1);
        int i = left, j = mid + 1;

        for (int k = left; k <= right; k++) {
            metrics.incrementComparisons();
            if (i > mid) arr[k] = aux[j++];
            else if (j > right) arr[k] = aux[i++];
            else if (aux[i] <= aux[j]) arr[k] = aux[i++];
            else arr[k] = aux[j++];
        }
        metrics.incrementAllocations(right - left + 1);
    }

    private static void insertionSort(int[] arr, int left, int right, Metrics metrics) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= left && arr[j] > key) {
                arr[j + 1] = arr[j--];
                metrics.incrementComparisons();
            }
            arr[j + 1] = key;
            metrics.incrementAllocations(1);
        }
    }

}