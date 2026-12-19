package algorithms.optimization;

import java.util.*;

public class TeamSelectionOptimizer {
    static class Unit {
        int count;
        int score;
        List<Integer> members = new ArrayList<Integer>();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        String[] names = new String[n];
        Map<String, Integer> id = new HashMap<String, Integer>();
        for (int i = 0; i < n; i++) {
            names[i] = in.next();
            id.put(names[i], i);
        }

        int[] score = new int[n];
        for (int i = 0; i < n; i++) score[i] = in.nextInt();

        int friendCount = in.nextInt();
        int[] friend = new int[n];
        Arrays.fill(friend, -1);
        for (int i = 0; i < friendCount; i++) {
            int a = id.get(in.next());
            int b = id.get(in.next());
            friend[a] = b;
            friend[b] = a;
        }

        int rivalCount = in.nextInt();
        int[][] rivals = new int[rivalCount][2];
        for (int i = 0; i < rivalCount; i++) {
            rivals[i][0] = id.get(in.next());
            rivals[i][1] = id.get(in.next());
        }
        int limit = in.nextInt();

        List<Unit> units = new ArrayList<Unit>();
        int[] unitOfPlayer = new int[n];
        Arrays.fill(unitOfPlayer, -1);
        for (int i = 0; i < n; i++) {
            if (unitOfPlayer[i] != -1) continue;
            Unit u = new Unit();
            u.members.add(i);
            if (friend[i] != -1) u.members.add(friend[i]);
            u.count = u.members.size();
            for (int p : u.members) {
                u.score += score[p];
                unitOfPlayer[p] = units.size();
            }
            units.add(u);
        }

        int unitCount = units.size();
        boolean[][] conflict = new boolean[unitCount][unitCount];
        boolean[] constrained = new boolean[unitCount];
        for (int[] rival : rivals) {
            int a = unitOfPlayer[rival[0]];
            int b = unitOfPlayer[rival[1]];
            constrained[a] = constrained[b] = true;
            if (a == b) conflict[a][a] = true;
            else conflict[a][b] = conflict[b][a] = true;
        }

        List<Integer> search = new ArrayList<Integer>();
        List<Unit> freeUnits = new ArrayList<Unit>();
        for (int u = 0; u < unitCount; u++) {
            if (constrained[u]) search.add(u);
            else freeUnits.add(units.get(u));
        }

        int[] freeDp = new int[limit + 1];
        for (Unit u : freeUnits) {
            for (int budget = limit; budget >= u.score; budget--) {
                freeDp[budget] = Math.max(freeDp[budget],
                        freeDp[budget - u.score] + u.count);
            }
        }

        int k = search.size();
        int answer = 0;
        if (k < 31) {
            long totalMasks = 1L << k;
            for (long mask = 0; mask < totalMasks; mask++) {
                int cost = 0, count = 0;
                boolean valid = true;
                for (int i = 0; i < k && valid; i++) {
                    if ((mask & (1L << i)) == 0) continue;
                    int u = search.get(i);
                    if (conflict[u][u]) { valid = false; break; }
                    cost += units.get(u).score;
                    count += units.get(u).count;
                    for (int j = 0; j < i; j++) {
                        if ((mask & (1L << j)) != 0 && conflict[u][search.get(j)]) {
                            valid = false;
                            break;
                        }
                    }
                }
                if (!valid || cost > limit) continue;

                answer = Math.max(answer, count + freeDp[limit - cost]);
            }
        }
        System.out.println(answer);
    }
}
