package algorithms.grids;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class RotatingLadderShortestPath {
    static int rows, cols, length;
    static char[][] grid;
    static final int[] DR = {-1, 1, 0, 0};
    static final int[] DC = {0, 0, -1, 1};

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        rows = in.nextInt();
        cols = in.nextInt();
        if (rows <= 0 || cols <= 0) {
            System.out.println("Impossible");
            return;
        }
        grid = new char[rows][cols];

        int sourceCount = 0;
        int sr = rows, sc = cols, tr = rows, tc = cols;
        int sourceMinR = rows, sourceMinC = cols;
        for (int r = 0; r < rows; r++) {
            String token = in.next();
            if (token.length() == cols) {
                for (int c = 0; c < cols; c++) grid[r][c] = token.charAt(c);
            } else {
                grid[r][0] = token.charAt(0);
                for (int c = 1; c < cols; c++) grid[r][c] = in.next().charAt(0);
            }
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 'I') {
                    sourceCount++;
                    sourceMinR = Math.min(sourceMinR, r);
                    sourceMinC = Math.min(sourceMinC, c);
                } else if (grid[r][c] == 'L') {
                    tr = Math.min(tr, r);
                    tc = Math.min(tc, c);
                }
            }
        }

        int targetCount = countTargetCells();
        if (sourceCount == 0 || targetCount == 0) {
            System.out.println("Impossible");
            return;
        }

        length = sourceCount;
        boolean sourceHorizontal = isHorizontalSource(sourceMinR, sourceMinC);
        int startOrientation = sourceHorizontal ? 0 : 1;

        int targetOrientation;
        if (targetCount != length) {
            System.out.println("Impossible");
            return;
        }
        targetOrientation = isHorizontalTarget(tr, tc) ? 0 : 1;

        int[][][] distance = new int[rows][cols][2];
        for (int r = 0; r < rows; r++) for (int c = 0; c < cols; c++)
            distance[r][c][0] = distance[r][c][1] = -1;

        Queue<State> queue = new ArrayDeque<State>();
        distance[sourceMinR][sourceMinC][startOrientation] = 0;
        queue.add(new State(sourceMinR, sourceMinC, startOrientation));

        while (!queue.isEmpty()) {
            State cur = queue.remove();
            int steps = distance[cur.r][cur.c][cur.orientation];
            if (cur.r == tr && cur.c == tc && cur.orientation == targetOrientation) {
                System.out.println(steps);
                return;
            }

            for (int d = 0; d < 4; d++) {
                int nr = cur.r + DR[d], nc = cur.c + DC[d];
                if (validPosition(nr, nc, cur.orientation)
                        && distance[nr][nc][cur.orientation] == -1) {
                    distance[nr][nc][cur.orientation] = steps + 1;
                    queue.add(new State(nr, nc, cur.orientation));
                }
            }

            if (cur.orientation == 0) {
                // The current horizontal segment can lie at any row inside
                // the L-by-L square formed with a vertical placement.
                for (int squareTop = cur.r - length + 1; squareTop <= cur.r; squareTop++) {
                    if (!isSquareEmpty(squareTop, cur.c)) continue;
                    for (int offset = 0; offset < length; offset++) {
                        addRotation(squareTop, cur.c + offset, 1, steps, distance, queue);
                    }
                }
            } else {
                // Symmetrically, the current vertical segment can lie at any
                // column inside the square formed with a horizontal placement.
                for (int squareLeft = cur.c - length + 1; squareLeft <= cur.c; squareLeft++) {
                    if (!isSquareEmpty(cur.r, squareLeft)) continue;
                    for (int offset = 0; offset < length; offset++) {
                        addRotation(cur.r + offset, squareLeft, 0, steps, distance, queue);
                    }
                }
            }
        }

        System.out.println("Impossible");
    }

    static void addRotation(int r, int c, int orientation, int steps,
                            int[][][] distance, Queue<State> queue) {
        if (validPosition(r, c, orientation) && distance[r][c][orientation] == -1) {
            distance[r][c][orientation] = steps + 1;
            queue.add(new State(r, c, orientation));
        }
    }

    static boolean validPosition(int r, int c, int orientation) {
        if (orientation == 0) {
            if (r < 0 || r >= rows || c < 0 || c + length > cols) return false;
            for (int j = c; j < c + length; j++) if (grid[r][j] == 'B') return false;
        } else {
            if (r < 0 || r + length > rows || c < 0 || c >= cols) return false;
            for (int i = r; i < r + length; i++) if (grid[i][c] == 'B') return false;
        }
        return true;
    }

    static boolean isSquareEmpty(int r, int c) {
        if (r < 0 || c < 0 || r + length > rows || c + length > cols) return false;
        for (int i = r; i < r + length; i++) {
            for (int j = c; j < c + length; j++) {
                if (grid[i][j] == 'B') return false;
            }
        }
        return true;
    }

    static boolean isHorizontalSource(int r, int c) {
        return c + length <= cols && countSourceOnRow(r) == length;
    }

    static boolean isHorizontalTarget(int r, int c) {
        return c + length <= cols && countTargetOnRow(r) == length;
    }

    static int countSourceOnRow(int r) {
        int count = 0;
        for (int c = 0; c < cols; c++) if (grid[r][c] == 'I') count++;
        return count;
    }

    static int countTargetOnRow(int r) {
        int count = 0;
        for (int c = 0; c < cols; c++) if (grid[r][c] == 'L') count++;
        return count;
    }

    static int countTargetCells() {
        int count = 0;
        for (int r = 0; r < rows; r++) for (int c = 0; c < cols; c++)
            if (grid[r][c] == 'L') count++;
        return count;
    }

    static class State {
        int r, c, orientation;
        State(int r, int c, int orientation) {
            this.r = r;
            this.c = c;
            this.orientation = orientation;
        }
    }
}
