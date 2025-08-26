package com.github.simpl1fy.util;

public final class DeviceSpecs {
    private DeviceSpecs() {}

    public static String info() {
        StringBuilder sb = new StringBuilder();
        sb.append("OS: ").append(System.getProperty("os.name"))
          .append(" ").append(System.getProperty("os.version"))
          .append(" (").append(System.getProperty("os.arch")).append(")\n");
        sb.append("Java: ").append(System.getProperty("java.version"))
          .append(" (").append(System.getProperty("java.vendor")).append(")\n");
        sb.append("CPU Cores: ").append(Runtime.getRuntime().availableProcessors()).append("\n");
        long maxMem = Runtime.getRuntime().maxMemory();
        long totalMem = Runtime.getRuntime().totalMemory();
        long freeMem = Runtime.getRuntime().freeMemory();
        sb.append(String.format("Max Heap (Xmx): %.2f GB%n", maxMem / (1024.0 * 1024 * 1024)));
        sb.append(String.format("Total Heap now: %.2f GB%n", totalMem / (1024.0 * 1024 * 1024)));
        sb.append(String.format("Free Heap now: %.2f GB%n", freeMem / (1024.0 * 1024 * 1024)));
        return sb.toString();
    }
}
