package algorithms.geometry;

import java.io.InputStream;
import java.util.Scanner;

public class CableGridPathAnalyzer {
    static final int[] DR = {-1, 0, 1, 0};
    static final int[] DC = {0, 1, 0, -1};

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt(), m = in.nextInt();
        char[][] g = new char[n][m];
        for (int r = 0; r < n; r++) {
            String token = in.next();
            if (token.length() == m) {
                for (int c = 0; c < m; c++) g[r][c] = token.charAt(c);
            } else {
                g[r][0] = token.charAt(0);
                for (int c = 1; c < m; c++) g[r][c] = in.next().charAt(0);
            }
        }

        boolean[] hr = new boolean[n], vr = new boolean[m];
        for (int r = 0; r < n; r++) { hr[r] = true; for (int c = 0; c < m; c++) hr[r] &= g[r][c] != '.'; }
        for (int c = 0; c < m; c++) { vr[c] = true; for (int r = 0; r < n; r++) vr[c] &= g[r][c] != '.'; }

        boolean[][] cross = new boolean[n][m];
        for (int c = 0; c < m; c++) if (vr[c]) for (int r = 0; r < n; r++)
            if (c > 0 && c + 1 < m && g[r][c - 1] == 'C' && g[r][c + 1] == 'C') cross[r][c] = true;
        for (int r = 0; r < n; r++) if (hr[r]) for (int c = 0; c < m; c++)
            if (r > 0 && r + 1 < n && g[r - 1][c] == 'C' && g[r + 1][c] == 'C') cross[r][c] = true;

        boolean[][] cable = new boolean[n][m];
        int start = -1;
        for (int r = 0; r < n; r++) for (int c = 0; c < m; c++) {
            cable[r][c] = g[r][c] == 'C' || cross[r][c];
        }
        for (int r = 0; r < n; r++) for (int c = 0; c < m; c++) if (cable[r][c]) {
            int degree = 0;
            for (int d = 0; d < 4; d++) { int a = r + DR[d], b = c + DC[d];
                if (a >= 0 && a < n && b >= 0 && b < m && cable[a][b]) degree++; }
            if (degree == 1) start = r * m + c;
        }

        boolean[] seen = new boolean[n * m];
        int[] sh = new int[n], sv = new int[m];
        int cur = start, prev = -1;
        while (cur != -1 && !seen[cur]) {
            seen[cur] = true;
            int r = cur / m, c = cur % m, next = -1;
            for (int d = 0; d < 4; d++) { int a = r + DR[d], b = c + DC[d];
                if (a >= 0 && a < n && b >= 0 && b < m) { int id = a * m + b;
                    if (cable[a][b] && id != prev && !seen[id]) { next = id; break; }
                }
            }
            if (cross[r][c] && prev != -1) {
                int pr = prev / m, pc = prev % m, sign = g[r][c] == 'C' ? 1 : -1;
                if (pr == r) sv[c] += (pc < c ? 1 : -1) * sign;
                else sh[r] += (pr < r ? 1 : -1) * sign;
            }
            prev = cur; cur = next;
        }
        long answer = 0;
        for (int r = 0; r < n; r++) if (hr[r]) answer += Math.abs(sh[r]) / 2;
        for (int c = 0; c < m; c++) if (vr[c]) answer += Math.abs(sv[c]) / 2;
        System.out.println(answer);
    }
}
