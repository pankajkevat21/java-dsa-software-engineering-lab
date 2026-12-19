package algorithms.scheduling;

import java.io.BufferedInputStream;
import java.io.IOException;

public class TrafficSignalScheduler {
    private static class FastScanner {
        private final BufferedInputStream input = new BufferedInputStream(System.in);
        private final byte[] buffer = new byte[1 << 16];
        private int pointer;
        private int length;

        private int read() throws IOException {
            if (pointer >= length) {
                length = input.read(buffer);
                pointer = 0;
                if (length <= 0) {
                    return -1;
                }
            }
            return buffer[pointer++];
        }

        long nextLong() throws IOException {
            int c;
            do {
                c = read();
            } while (c <= ' ' && c != -1);

            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = read();
            }

            long value = 0;
            while (c > ' ') {
                value = value * 10 + c - '0';
                c = read();
            }
            return sign * value;
        }
    }

    private static class Phase {
        long regularVehicles;
        long regularWait;
        final long maximumWait;
        final long serviceRate;
        long emergencyVehicles;
        long emergencyWait;
        long pedestrians;
        long pedestrianWait;

        Phase(long regularVehicles, long regularWait, long maximumWait,
              long serviceRate, long emergencyVehicles, long emergencyWait,
              long pedestrians, long pedestrianWait) {
            this.regularVehicles = regularVehicles;
            this.regularWait = regularVehicles > 0 ? regularWait : 0;
            this.maximumWait = maximumWait;
            this.serviceRate = serviceRate;
            this.emergencyVehicles = emergencyVehicles;
            this.emergencyWait = emergencyVehicles > 0 ? emergencyWait : 0;
            this.pedestrians = pedestrians;
            this.pedestrianWait = pedestrians > 0 ? pedestrianWait : 0;
        }
    }

    private static boolean hasEmergency(Phase[] phases) {
        for (Phase phase : phases) {
            if (phase.emergencyVehicles > 0) {
                return true;
            }
        }
        return false;
    }

    private static int selectEmergency(Phase[] phases) {
        int selected = -1;
        for (int i = 0; i < phases.length; i++) {
            Phase phase = phases[i];
            if (phase.emergencyVehicles == 0) {
                continue;
            }
            if (selected == -1
                    || phase.emergencyWait > phases[selected].emergencyWait) {
                selected = i;
            }
        }
        return selected;
    }

    private static int selectPedestrian(Phase[] phases, long priorityThreshold) {
        int selected = -1;
        for (int i = 0; i < phases.length; i++) {
            Phase phase = phases[i];
            if (phase.pedestrians == 0 || phase.pedestrianWait < priorityThreshold) {
                continue;
            }
            if (selected == -1
                    || phase.pedestrianWait > phases[selected].pedestrianWait) {
                selected = i;
            }
        }
        return selected;
    }

    private static int selectMaximumWait(Phase[] phases) {
        int selected = -1;
        for (int i = 0; i < phases.length; i++) {
            Phase phase = phases[i];
            if (phase.regularVehicles == 0 || phase.regularWait < phase.maximumWait) {
                continue;
            }
            if (selected == -1
                    || phase.regularWait > phases[selected].regularWait) {
                selected = i;
            }
        }
        return selected;
    }

    private static int selectCongestion(
            Phase[] phases, long congestionThreshold, long congestionBonus,
            int previousPhase) {
        boolean anotherRegularPhase = false;
        if (previousPhase >= 0 && previousPhase < phases.length) {
            for (int i = 0; i < phases.length; i++) {
                if (i != previousPhase && phases[i].regularVehicles > 0) {
                    anotherRegularPhase = true;
                    break;
                }
            }
        }

        int selected = -1;
        long bestScore = Long.MIN_VALUE;

        for (int i = 0; i < phases.length; i++) {
            Phase phase = phases[i];
            boolean hasWork = phase.regularVehicles > 0 || phase.pedestrians > 0;
            if (!hasWork) {
                continue;
            }

            if (anotherRegularPhase && i == previousPhase) {
                continue;
            }

            long score = 2L * phase.regularVehicles + phase.regularWait;
            if (phase.regularVehicles >= congestionThreshold) {
                score += congestionBonus;
            }

            if (selected == -1 || score > bestScore) {
                selected = i;
                bestScore = score;
            }
        }

        return selected;
    }

    private static long greenDuration(
            Phase phase, long minimumGreen, long maximumGreen, long pedestrianExtension) {
        long base;
        if (phase.regularVehicles == 0) {
            base = minimumGreen;
        } else {
            base = (phase.regularVehicles + phase.serviceRate - 1)
                    / phase.serviceRate;
            base = Math.max(minimumGreen, Math.min(maximumGreen, base));
        }

        if (phase.pedestrians > 0) {
            return Math.min(maximumGreen, base + pedestrianExtension);
        }
        return base;
    }

    private static boolean hasWork(Phase[] phases) {
        for (Phase phase : phases) {
            if (phase.regularVehicles > 0
                    || phase.emergencyVehicles > 0
                    || phase.pedestrians > 0) {
                return true;
            }
        }
        return false;
    }

    private static void updateWaitingTimes(Phase[] phases, long elapsed) {
        for (Phase phase : phases) {
            if (phase.regularVehicles > 0) {
                phase.regularWait += elapsed;
            } else {
                phase.regularWait = 0;
            }

            if (phase.emergencyVehicles > 0) {
                phase.emergencyWait += elapsed;
            } else {
                phase.emergencyWait = 0;
            }

            if (phase.pedestrians > 0) {
                phase.pedestrianWait += elapsed;
            } else {
                phase.pedestrianWait = 0;
            }
        }
    }

    public static void main(String[] args) throws Exception {
        FastScanner scanner = new FastScanner();

        int phaseCount = (int) scanner.nextLong();
        long minimumGreen = scanner.nextLong();
        long maximumGreen = scanner.nextLong();
        long pedestrianPriority = scanner.nextLong();
        long congestionThreshold = scanner.nextLong();
        long congestionBonus = scanner.nextLong();
        long pedestrianExtension = scanner.nextLong();
        int previousPhase = (int) scanner.nextLong() - 1;

        Phase[] phases = new Phase[phaseCount];
        for (int i = 0; i < phaseCount; i++) {
            phases[i] = new Phase(
                    scanner.nextLong(),
                    scanner.nextLong(),
                    scanner.nextLong(),
                    scanner.nextLong(),
                    scanner.nextLong(),
                    scanner.nextLong(),
                    scanner.nextLong(),
                    scanner.nextLong());
        }

        long elapsed = 0;

        while (hasWork(phases)) {
            int selected;

            if (hasEmergency(phases)) {
                selected = selectEmergency(phases);
            } else {
                selected = selectPedestrian(phases, pedestrianPriority);
                if (selected == -1) {
                    selected = selectMaximumWait(phases);
                }
                if (selected == -1) {
                    selected = selectCongestion(
                            phases,
                            congestionThreshold,
                            congestionBonus,
                            previousPhase);
                }
            }

            if (selected == -1) {
                break;
            }

            Phase phase = phases[selected];
            long duration = greenDuration(
                    phase,
                    minimumGreen,
                    maximumGreen,
                    pedestrianExtension);

            long remaining = duration;

            // Emergency vehicles are served instantly.
            phase.emergencyVehicles = 0;

            // A pedestrian request is one request and consumes pedestrianExtension time.
            if (phase.pedestrians > 0) {
                if (remaining >= pedestrianExtension) {
                    remaining -= pedestrianExtension;
                    phase.pedestrians = 0;
                } else {
                    // The incomplete request occupies the remaining green time.
                    remaining = 0;
                }
            }

            if (phase.regularVehicles > 0 && remaining > 0) {
                long canServe = remaining * phase.serviceRate;
                long served = Math.min(phase.regularVehicles, canServe);
                phase.regularVehicles -= served;
            }

            elapsed += duration;
            updateWaitingTimes(phases, duration);
            previousPhase = selected;
        }

        System.out.println(elapsed);
    }
}
