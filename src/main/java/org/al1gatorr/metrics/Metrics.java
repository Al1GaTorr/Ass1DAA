package org.al1gatorr.metrics;

public class Metrics {
    private long startTime;
    private long endTime;
    private int comparisons;
    private int allocations; // добавили счётчик аллокаций
    private int depth;

    public void start() { startTime = System.nanoTime(); }
    public void stop() { endTime = System.nanoTime(); }
    public long getTime() { return endTime - startTime; }

    public void incrementComparisons() { comparisons++; }
    public int getComparisons() { return comparisons; }

    public void incrementAllocations(int n) { allocations += n; } // <-- новый метод
    public int getAllocations() { return allocations; }

    public void setDepth(int d) { depth = d; }
    public int getDepth() { return depth; }
}
