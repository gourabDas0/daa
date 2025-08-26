package com.github.simpl1fy.sort;

import java.util.Random;

public class QuickSort implements SortAlgorithm {
    private final Random rng = new Random(12345);

    @Override
    public void sort(int[] a) {
        if(a == null || a.length < 2) return;
        quick(a, 0, a.length-1);
    }

    private void quick(int[] a, int l, int r) {
        while(l < r) {
            int p = partition(a, l, r);
            if (p - 1 - l < r - (p + 1)) {
                quick(a, l, p - 1);
                l = p + 1;
            } else {
                quick(a, p + 1, r);
                r = p - 1;
            }
        }
    }

    private int partition(int[] a, int l, int r) {
        int pivotIndex = l + rng.nextInt(r - l + 1);
        swap(a, pivotIndex, r);
        int pivot = a[r];
        int i = l - 1;
        for (int j = l; j < r; j++) {
            if (a[j] <= pivot) {
                i++;
                swap(a, i, j);
            }
        }
        swap(a, i + 1, r);
        return i + 1;
    }

    private void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
