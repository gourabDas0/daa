package com.github.simpl1fy.chart;

import com.github.simpl1fy.bench.BenchmarkResult;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public final class ChartService {
    public static JFreeChart buildBar(String title, String xLabel, String yLabel, BenchmarkResult result) {
        result.ensureSameLength();
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        int[] sizes = result.sizes();
        double[] times = result.timesMs();

        for (int i = 0; i < sizes.length; i++) {
            dataset.addValue(times[i], "Time (ms)", String.valueOf(sizes[i]));
        }

        JFreeChart chart = ChartFactory.createBarChart(
                title, xLabel, yLabel,
                dataset, PlotOrientation.VERTICAL,
                true, true, false
        );
        chart.getTitle().setFont(new Font("Dialog", Font.BOLD, 16));
        return chart;
    }

    public static void savePng(JFreeChart chart, String filename, int w, int h) {
        try {
            ChartUtils.saveChartAsPNG(new File(filename), chart, w, h);
            System.out.println("Saved chart: " + filename);
        } catch (IOException e) {
            System.err.println("Failed to save chart " + filename + ": " + e.getMessage());
        }
    }

    public static void showTabbed(String specs, JFreeChart... charts) {
        JFrame frame = new JFrame("DAA: Independent Analyses");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(1000, 720);
        frame.setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        JTextArea area = new JTextArea(specs);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        tabs.addTab("Device Specs", new JScrollPane(area));

        for (JFreeChart chart : charts) {
            tabs.addTab(chart.getTitle().getText(), new org.jfree.chart.ChartPanel(chart));
        }

        frame.setContentPane(tabs);
        frame.setVisible(true);
    }
}
