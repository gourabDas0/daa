package com.github.simpl1fy.bench;

public record BenchmarkResult(int[] sizes, double[] timesMs) {
    public void ensureSameLength() {
        if (sizes.length != timesMs.length) throw new IllegalArgumentException("Mismatched lengths.");
    }
}
