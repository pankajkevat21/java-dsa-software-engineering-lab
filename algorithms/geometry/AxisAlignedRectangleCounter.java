package algorithms.geometry;

import java.io.BufferedInputStream;
import java.io.IOException;

public class AxisAlignedRectangleCounter {
    private static class Line {
        int x1, y1, x2, y2;
        boolean horizontal;

        Line(int x1, int y1, int x2, int y2) {
            this.x1 = x1;
            this.y1 = y1;
            this.x2 = x2;
            this.y2 = y2;
            horizontal = y1 == y2;
        }
    }

    private static boolean contains(int value, int a, int b) {
        return value >= Math.min(a, b) && value <= Math.max(a, b);
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner();
        int n = fs.nextInt();
        if (n < 0) return;

        Line[] horizontal = new Line[n];
        Line[] vertical = new Line[n];
        int hCount = 0, vCount = 0;

        for (int i = 0; i < n; i++) {
            int x1 = fs.nextInt();
            int y1 = fs.nextInt();
            int x2 = fs.nextInt();
            int y2 = fs.nextInt();
            Line line = new Line(x1, y1, x2, y2);
            if (line.horizontal) horizontal[hCount++] = line;
            else vertical[vCount++] = line;
        }

        long rectangles = 0;
        for (int i = 0; i < hCount; i++) {
            for (int j = i + 1; j < hCount; j++) {
                Line top = horizontal[i];
                Line bottom = horizontal[j];
                if (top.y1 == bottom.y1) continue;

                int leftX = Math.max(Math.min(top.x1, top.x2), Math.min(bottom.x1, bottom.x2));
                int rightX = Math.min(Math.max(top.x1, top.x2), Math.max(bottom.x1, bottom.x2));
                if (leftX >= rightX) continue;

                for (int k = 0; k < vCount; k++) {
                    for (int l = k + 1; l < vCount; l++) {
                        Line left = vertical[k];
                        Line right = vertical[l];
                        if (left.x1 == right.x1) continue;

                        int leftVerticalX = left.x1;
                        int rightVerticalX = right.x1;
                        if (!contains(leftVerticalX, leftX, rightX)
                                || !contains(rightVerticalX, leftX, rightX)) continue;

                        int topY = top.y1;
                        int bottomY = bottom.y1;
                        if (contains(topY, left.y1, left.y2)
                                && contains(bottomY, left.y1, left.y2)
                                && contains(topY, right.y1, right.y2)
                                && contains(bottomY, right.y1, right.y2)) {
                            rectangles++;
                        }
                    }
                }
            }
        }

        System.out.println(rectangles);
    }

    private static class FastScanner {
        private final BufferedInputStream in = new BufferedInputStream(System.in);
        private final byte[] buffer = new byte[1 << 16];
        private int pointer = 0, length = 0;

        private int read() throws IOException {
            if (pointer >= length) {
                length = in.read(buffer);
                pointer = 0;
                if (length <= 0) return -1;
            }
            return buffer[pointer++];
        }

        int nextInt() throws IOException {
            int c;
            do {
                c = read();
                if (c == -1) return -1;
            } while (c <= ' ');

            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = read();
            }
            int value = 0;
            while (c > ' ') {
                value = value * 10 + c - '0';
                c = read();
            }
            return value * sign;
        }
    }
}
