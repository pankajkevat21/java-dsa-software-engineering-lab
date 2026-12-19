package algorithms.geometry;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class MinimumSafeRectangleArea {
    static long getMinGap(long[] a, long[] b, long low, long high) {
        List<long[]> blocked = new ArrayList<>();
        for (int i = 0; i < a.length; i++) {
            long left = Math.max(low + 1, a[i] + 1);
            long right = Math.min(high - 1, b[i] - 1);
            if (left <= right) blocked.add(new long[]{left, right});
        }

        if (blocked.isEmpty()) return high > low ? 1 : 0;
        blocked.sort(Comparator.comparingLong(interval -> interval[0]));

        List<long[]> merged = new ArrayList<>();
        for (long[] current : blocked) {
            if (merged.isEmpty()
                    || current[0] > merged.get(merged.size() - 1)[1] + 1) {
                merged.add(new long[]{current[0], current[1]});
            } else {
                long[] last = merged.get(merged.size() - 1);
                last[1] = Math.max(last[1], current[1]);
            }
        }

        long previous = low;
        for (long[] interval : merged) {
            if (interval[0] - previous >= 2) return 1;
            previous = interval[1] + 1;
        }
        if (high - previous + 1 >= 2) return 1;

        TreeSet<Long> safePoints = new TreeSet<>();
        safePoints.add(low);
        safePoints.add(high);
        for (long[] interval : merged) {
            if (interval[0] - 1 >= low) safePoints.add(interval[0] - 1);
            if (interval[1] + 1 <= high) safePoints.add(interval[1] + 1);
        }

        List<Long> points = new ArrayList<>(safePoints);
        long answer = Long.MAX_VALUE;
        for (int i = 1; i < points.size(); i++) {
            answer = Math.min(answer, points.get(i) - points.get(i - 1));
        }
        return answer;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        List<Long> tokens = new ArrayList<>();
        String line;

        while ((line = reader.readLine()) != null) {
            StringTokenizer tokenizer = new StringTokenizer(line);
            while (tokenizer.hasMoreTokens()) {
                tokens.add(Long.parseLong(tokenizer.nextToken()));
            }
        }

        if (tokens.isEmpty()) return;

        int index = 0;
        int n = tokens.get(index++).intValue();
        long[] x1 = new long[n], x2 = new long[n];
        long[] y1 = new long[n], y2 = new long[n];

        for (int i = 0; i < n; i++) {
            long a = tokens.get(index++);
            long b = tokens.get(index++);
            long c = tokens.get(index++);
            long d = tokens.get(index++);
            x1[i] = Math.min(a, c);
            x2[i] = Math.max(a, c);
            y1[i] = Math.min(b, d);
            y2[i] = Math.max(b, d);
        }

        long px1 = tokens.get(index++), py1 = tokens.get(index++);
        long px2 = tokens.get(index++), py2 = tokens.get(index++);

        long minWidth = getMinGap(x1, x2, Math.min(px1, px2), Math.max(px1, px2));
        long minHeight = getMinGap(y1, y2, Math.min(py1, py2), Math.max(py1, py2));

        System.out.println(minWidth * minHeight);
    }
}
