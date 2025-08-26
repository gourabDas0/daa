package com.github.simpl1fy.bench;

import com.github.simpl1fy.sort.SortAlgorithm;
import com.github.simpl1fy.util.RandomData;

public class Benchmarker {
    private final int[] sizes;
    private final int trials;
    private final Long baseSeed; // null => non-deterministic

    public Benchmarker(int[] sizes, int trials, Long baseSeed) {
        this.sizes = sizes;
        this.trials = trials;
        this.baseSeed = baseSeed;
    }

    public BenchmarkResult run(SortAlgorithm algo) {
        double[] avgMs = new double[sizes.length];

        for (int i = 0; i < sizes.length; i++) {
            int n = sizes[i];
            long totalNs = 0L;

            for (int t = 0; t < trials; t++) {
                long seed = (baseSeed == null ? System.nanoTime() : baseSeed + i * 9973L + t * 131L);
                int[] arr = RandomData.randomIntArray(n, seed);
                long start = System.nanoTime();
                algo.sort(arr);
                long end = System.nanoTime();
                if (!RandomData.isSorted(arr)) throw new AssertionError(algo.name() + " failed");
                totalNs += (end - start);
            }

            avgMs[i] = totalNs / (1_000_000.0 * trials);
            System.out.printf("%s n=%d -> %.3f ms (avg of %d)%n", algo.name(), n, avgMs[i], trials);
        }

        return new BenchmarkResult(sizes, avgMs);
    }
}
