package com.github.simpl1fy;

import com.github.simpl1fy.bench.BenchmarkResult;
import com.github.simpl1fy.bench.Benchmarker;
import com.github.simpl1fy.chart.ChartService;
import com.github.simpl1fy.sort.MergeSort;
import com.github.simpl1fy.sort.QuickSort;
import com.github.simpl1fy.sort.SortAlgorithm;
import com.github.simpl1fy.util.DeviceSpecs;
import org.jfree.chart.JFreeChart; 

public class App {
    // ---- EDIT THESE FOR YOUR LAB ----
    private static final int[] SIZES = { 5_000, 10_000, 20_000, 50_000 }; // independent analysis x-axis
    private static final int TRIALS = 5;                                   // average per size
    private static final Long FIXED_SEED = 42L;                            // null => non-deterministic

    public static void main(String[] args) {
        System.out.println("=== Device Specifications ===");
        String specs = DeviceSpecs.info();
        System.out.println(specs);

        Benchmarker runner = new Benchmarker(SIZES, TRIALS, FIXED_SEED);

        // ---- Analyze Quick Sort independently ----
        SortAlgorithm quick = new QuickSort();
        BenchmarkResult quickRes = runner.run(quick);
        JFreeChart quickChart = ChartService.buildBar(
                "Quick Sort Analysis", "Array Size (n)", "Time (ms)", quickRes);
        ChartService.savePng(quickChart, "quick_sort_analysis.png", 900, 600);

        // ---- Analyze Merge Sort independently ----
        SortAlgorithm merge = new MergeSort();
        BenchmarkResult mergeRes = runner.run(merge);
        JFreeChart mergeChart = ChartService.buildBar(
                "Merge Sort Analysis", "Array Size (n)", "Time (ms)", mergeRes);
        ChartService.savePng(mergeChart, "merge_sort_analysis.png", 900, 600);

        // ---- Show UI (tabs: specs, quick chart, merge chart) ----
        ChartService.showTabbed(specs, quickChart, mergeChart);
    }
}
