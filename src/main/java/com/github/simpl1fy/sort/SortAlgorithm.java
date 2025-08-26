package com.github.simpl1fy.sort;

public interface SortAlgorithm {
    void sort(int[] a);
    default String name() { return getClass().getSimpleName(); }
}
