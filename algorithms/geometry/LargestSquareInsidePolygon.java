package algorithms.geometry;

import java.io.*;
import java.util.*;

public class LargestSquareInsidePolygon {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        int[] x = new int[n], y = new int[n];

        for (int i = 0; i < n; i++) {
            x[i] = fs.nextInt() * 10;
            y[i] = fs.nextInt() * 10;
        }

        final int maxC = 305;
        int[][] inside = new int[maxC][maxC];
        for (int i = 0; i < maxC; i++) {
            for (int j = 0; j < maxC; j++) {
                int cx2 = 2 * i + 1, cy2 = 2 * j + 1;
                boolean in = false;
                for (int k = 0; k < n; k++) {
                    int next = (k + 1) % n;
                    if ((2 * y[k] > cy2) != (2 * y[next] > cy2)
                            && 2 * x[k] > cx2) {
                        in = !in;
                    }
                }
                inside[i][j] = in ? 1 : 0;
            }
        }

        int[][] prefix = new int[maxC + 1][maxC + 1];
        for (int i = 0; i < maxC; i++) {
            for (int j = 0; j < maxC; j++) {
                prefix[i + 1][j + 1] = inside[i][j] + prefix[i][j + 1]
                        + prefix[i + 1][j] - prefix[i][j];
            }
        }

        int maxH = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int next = (i + 1) % n;
            int length = Math.abs(x[i] - x[next]) + Math.abs(y[i] - y[next]);
            maxH = Math.min(maxH, (length - 1) / 2);
        }

        long bestProduct = 0;
        for (int h = 1; h <= maxH; h++) {
            int side = 2 * h + 1;
            long area = 0;
            for (int i = h; i + h < maxC; i++) {
                for (int j = h; j + h < maxC; j++) {
                    int x1 = i - h, y1 = j - h;
                    int x2 = i + h, y2 = j + h;
                    int sum = prefix[x2 + 1][y2 + 1] - prefix[x1][y2 + 1]
                            - prefix[x2 + 1][y1] + prefix[x1][y1];
                    if (sum == side * side) area++;
                }
            }
            bestProduct = Math.max(bestProduct, (long) h * area);
        }

        System.out.printf(Locale.US, "%.2f%n", bestProduct / 1000.0 + 1e-9);
    }

    private static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr, len;
        FastScanner(InputStream in) { this.in = in; }
        int nextInt() throws IOException {
            int c;
            do c = read(); while (c <= ' ');
            int value = 0;
            while (c > ' ') { value = value * 10 + c - '0'; c = read(); }
            return value;
        }
        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer); ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }
    }
}
