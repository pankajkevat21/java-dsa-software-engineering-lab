package algorithms.grids;

import java.io.*;
import java.util.*;

public class RotatingGravityGrid {
    static char[][] gravity(char[][] a) {
        int r = a.length, c = a[0].length;
        for (int col = 0; col < c; col++) {
            int write = r - 1;
            for (int row = r - 1; row >= 0; row--) {
                if (a[row][col] == '*') {
                    a[write--][col] = '*';
                }
            }
            while (write >= 0) a[write--][col] = '.';
        }
        return a;
    }

    static char[][] rotateRight(char[][] a) {
        int r = a.length, c = a[0].length;
        char[][] b = new char[c][r];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                b[j][r - 1 - i] = a[i][j];
        return b;
    }

    static char[][] rotateLeft(char[][] a) {
        int r = a.length, c = a[0].length;
        char[][] b = new char[c][r];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                b[c - 1 - j][i] = a[i][j];
        return b;
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner();
        int m = fs.nextInt(), n = fs.nextInt();
        char[][] box = new char[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                box[i][j] = fs.next().charAt(0);

        gravity(box);
        int k = fs.nextInt();
        for (int i = 0; i < k; i++) {
            String instruction = fs.next();
            box = instruction.equals("right") ? rotateRight(box) : rotateLeft(box);
            gravity(box);
        }

        StringBuilder out = new StringBuilder();
        for (char[] row : box) {
            for (int j = 0; j < row.length; j++) {
                if (j > 0) out.append(' ');
                out.append(row[j]);
            }
            out.append('\n');
        }
        System.out.print(out);
    }

    static class FastScanner {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        String next() throws IOException {
            while (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return null;
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }
        int nextInt() throws IOException { return Integer.parseInt(next()); }
    }
}
