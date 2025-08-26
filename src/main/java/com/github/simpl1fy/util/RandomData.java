package com.github.simpl1fy.util;

import java.util.Random;

public final class RandomData {
    private RandomData() {}

    public static int[] randomIntArray(int n, Long seed) {
        Random rng = (seed == null) ? new Random() : new Random(seed);
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = rng.nextInt();
        return a;
    }

    public static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) if (a[i] < a[i - 1]) return false;
        return true;
    }
}
