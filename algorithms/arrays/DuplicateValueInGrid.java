package algorithms.arrays;

import java.util.HashMap;

public class DuplicateValueInGrid {
    public static void main(String[] args) {
        int a = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        int[][] grid = {
                {1, 2, 3},
                {4, 4, 6},
                {7, 8, 9}
        };
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (map.containsKey(grid[i][j])) {
                    a = grid[i][j];
                    break;
                }
                map.put(grid[i][j], i);
            }
        }
        System.out.println(a);
    }
}
