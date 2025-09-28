package org.al1gatorr.select;


import org.al1gatorr.metrics.Metrics;
import org.al1gatorr.metrics.DepthTracker;
import java.util.Arrays;

public class DeterministicSelect {

    public static int select(int[] arr, int k, Metrics metrics) {
        DepthTracker depth = new DepthTracker();
        return select(arr, 0, arr.length - 1, k, metrics, depth);
    }
    public static int select(int[] arr, int k, Metrics metrics, DepthTracker depth) {
        return select(arr, 0, arr.length - 1, k, metrics, depth);
    }

    private static int select(int[] arr, int left, int right, int k, Metrics metrics, DepthTracker depth) {
        depth.enter();

        // если мало элементов — сортируем и возвращаем
        if (right - left + 1 <= 5) {
            Arrays.sort(arr, left, right + 1);
            depth.exit();
            return arr[left + k];
        }

        // делим на группы по 5 и находим медианы
        int numMedians = 0;
        for (int i = left; i <= right; i += 5) {
            int subRight = Math.min(i + 4, right);
            Arrays.sort(arr, i, subRight + 1);
            int medianIndex = i + (subRight - i) / 2;
            swap(arr, left + numMedians, medianIndex);
            numMedians++;
            metrics.incrementAllocations(1); // считаем swap как выделение
        }

        // находим медиану медиан
        int pivot = select(arr, left, left + numMedians - 1, numMedians / 2, metrics, depth);

        // делим по pivot
        int pivotIndex = partition(arr, left, right, pivot, metrics);

        int rank = pivotIndex - left; // положение pivot
        if (k == rank) {
            depth.exit();
            return arr[pivotIndex];
        } else if (k < rank) {
            int res = select(arr, left, pivotIndex - 1, k, metrics, depth);
            depth.exit();
            return res;
        } else {
            int res = select(arr, pivotIndex + 1, right, k - rank - 1, metrics, depth);
            depth.exit();
            return res;
        }
    }

    private static int partition(int[] arr, int left, int right, int pivot, Metrics metrics) {
        // находим индекс pivot
        int pivotIndex = left;
        for (int i = left; i <= right; i++) {
            metrics.incrementComparisons();
            if (arr[i] == pivot) {
                pivotIndex = i;
                break;
            }
        }
        swap(arr, pivotIndex, right); // перемещаем pivot в конец

        int storeIndex = left;
        for (int i = left; i < right; i++) {
            metrics.incrementComparisons();
            if (arr[i] < pivot) {
                swap(arr, storeIndex, i);
                metrics.incrementAllocations(2);
                storeIndex++;
            }
        }
        swap(arr, storeIndex, right);
        metrics.incrementAllocations(2);
        return storeIndex;
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }


}
