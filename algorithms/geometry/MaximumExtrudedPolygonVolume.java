package algorithms.geometry;

import java.util.Scanner;

public class MaximumExtrudedPolygonVolume {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        double[] x = new double[n], y = new double[n];
        for (int i = 0; i < n; i++) { x[i] = sc.nextDouble(); y[i] = sc.nextDouble(); }

        double area2 = 0, perimeter = 0, minEdge = Double.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int next = (i + 1) % n;
            area2 += x[i] * y[next] - x[next] * y[i];
            double edge = Math.abs(x[i] - x[next]) + Math.abs(y[i] - y[next]);
            perimeter += edge;
            minEdge = Math.min(minEdge, edge);
        }

        double initialArea = Math.abs(area2) / 2.0, maxVolume = 0;
        for (int step = 1; ; step++) {
            double h = step * 0.1;
            if (minEdge - 2 * h < 0.1 - 1e-9) break;
            double currentArea = initialArea - perimeter * h + 4 * h * h;
            if (currentArea <= 0) break;
            maxVolume = Math.max(maxVolume, currentArea * h);
        }
        System.out.printf("%.2f%n", maxVolume);
        sc.close();
    }
}
