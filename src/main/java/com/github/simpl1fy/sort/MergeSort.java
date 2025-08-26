package com.github.simpl1fy.sort;

import java.util.Arrays;

public class MergeSort implements SortAlgorithm {
    @Override
    public void sort(int[] a) {
        if (a == null || a.length < 2) return;
        int n = a.length;
        int[] aux = Arrays.copyOf(a, n);

        for (int width = 1; width < n; width <<= 1) {
            for (int i = 0; i < n; i += (width << 1)) {
                int left = i;
                int mid = Math.min(i + width, n);
                int right = Math.min(i + (width << 1), n);
                merge(a, aux, left, mid, right);
            }
        }
    }

    private void merge(int[] a, int[] aux, int left, int mid, int right) {
        System.arraycopy(a, left, aux, left, right - left);
        int i = left, j = mid, k = left;
        while (i < mid && j < right) {
            if (aux[i] <= aux[j]) a[k++] = aux[i++];
            else a[k++] = aux[j++];
        }
        while (i < mid) a[k++] = aux[i++];
        while (j < right) a[k++] = aux[j++];
    }
}
