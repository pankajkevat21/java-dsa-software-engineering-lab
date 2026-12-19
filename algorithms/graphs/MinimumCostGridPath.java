package algorithms.graphs;

import java.util.PriorityQueue;
import java.util.Scanner;

public class MinimumCostGridPath {
    private static final int[] DR = {-1, -1, -1, 0, 0, 1, 1, 1};
    private static final int[] DC = {-1, 0, 1, -1, 1, -1, 0, 1};
    private static final long INF = Long.MAX_VALUE / 4;

    private static class State implements Comparable<State> {
        int cell;
        long cost;

        State(int cell, long cost) {
            this.cell = cell;
            this.cost = cost;
        }

        @Override
        public int compareTo(State other) {
            return Long.compare(cost, other.cost);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();

        int[][] value = new int[n][m];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) value[r][c] = in.nextInt();
        }

        int startR = in.nextInt() - 1;
        int startC = in.nextInt() - 1;
        int targetR = in.nextInt() - 1;
        int targetC = in.nextInt() - 1;

        boolean[][] blocked = new boolean[n][m];
        int k = in.nextInt();
        for (int i = 0; i < k; i++) {
            int r = in.nextInt() - 1;
            int c = in.nextInt() - 1;
            blocked[r][c] = true;
        }

        long[][] distance = new long[n][m];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) distance[r][c] = INF;
        }

        PriorityQueue<State> pq = new PriorityQueue<State>();
        distance[startR][startC] = 0;
        pq.add(new State(startR * m + startC, 0));

        while (!pq.isEmpty()) {
            State current = pq.poll();
            int r = current.cell / m;
            int c = current.cell % m;
            if (current.cost != distance[r][c]) continue;
            if (r == targetR && c == targetC) {
                System.out.println(current.cost);
                return;
            }

            for (int d = 0; d < 8; d++) {
                int nr = r + DR[d];
                int nc = c + DC[d];
                if (nr < 0 || nr >= n || nc < 0 || nc >= m || blocked[nr][nc]) continue;

                // To make (nr,nc) the unique maximum neighbor, it must exceed
                // every other unblocked neighbor and, when necessary, the
                // current cell itself.
                int highestCompetitor = value[r][c];
                for (int other = 0; other < 8; other++) {
                    int or = r + DR[other];
                    int oc = c + DC[other];
                    if (or < 0 || or >= n || oc < 0 || oc >= m || blocked[or][oc]) continue;
                    if (or == nr && oc == nc) continue;
                    highestCompetitor = Math.max(highestCompetitor, value[or][oc]);
                }

                long add = Math.max(0L, (long) highestCompetitor - value[nr][nc] + 1L);
                long nextCost = current.cost + add;
                if (nextCost < distance[nr][nc]) {
                    distance[nr][nc] = nextCost;
                    pq.add(new State(nr * m + nc, nextCost));
                }
            }
        }

        // The statement does not specify an unreachable-case output. -1 is
        // used when blocked cells disconnect the source from the destination.
        System.out.println(-1);
    }
}
