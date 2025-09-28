package org.al1gatorr.bench;

import org.al1gatorr.metrics.Metrics;
import org.al1gatorr.metrics.DepthTracker;
import org.al1gatorr.select.DeterministicSelect;
import org.al1gatorr.sort.MergeSort;
import org.al1gatorr.sort.QuickSort;

import org.openjdk.jmh.annotations.*;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@State(Scope.Thread)
public class BenchMark {

    int[] arr;
    int k;

    @Setup(Level.Invocation)
    public void setup() {
        Random rand = new Random();
        arr = rand.ints(10000, 0, 1_000_000).toArray();
        k = rand.nextInt(arr.length);
    }

    @Benchmark
    public int mergeSortBenchmark() {
        int[] copy = arr.clone();
        Metrics metrics = new Metrics();
        DepthTracker depth = new DepthTracker();

        metrics.start();
        MergeSort.sort(copy, metrics, depth); // публичный метод сортировки
        metrics.stop();

        // можно вернуть k-й элемент для проверки
        return copy[k];
    }

    @Benchmark
    public int quickSortBenchmark() {
        int[] copy = arr.clone();
        Metrics metrics = new Metrics();
        DepthTracker depth = new DepthTracker();

        metrics.start();
        QuickSort.sort(copy, metrics, depth);
        metrics.stop();

        return copy[k];
    }

    @Benchmark
    public int deterministicSelectBenchmark() {
        int[] copy = arr.clone();
        Metrics metrics = new Metrics();

        metrics.start();
        int result = DeterministicSelect.select(copy, k, metrics); // только 3 аргумента
        metrics.stop();

        return result;
    }

    @Benchmark
    public int sortAndPickBenchmark() {
        int[] copy = arr.clone();

        Arrays.sort(copy);
        return copy[k];
    }
}
