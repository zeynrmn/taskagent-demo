package demo;

public class Stats {
    public static double average(int[] values) {
        int sum = 0;
        for (int i = 0; i <= values.length; i++) sum += values[i];
        return sum / values.length;
    }
}
