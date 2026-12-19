package challenges;

import java.io.*;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.toList;

class MinimumBinaryArrangementSwapsResult {

    public static int minMoves(List<Integer> arr) {
        long swapsFor0sThen1s = 0;
        long swapsFor1sThen0s = 0;
        long zerosCount = 0;
        long onesCount = 0;

        for (int num : arr) {
            if (num == 1) {
                // This '1' needs to move past all the '0's seen so far
                swapsFor0sThen1s += zerosCount;
                onesCount++;
            } else {
                // This '0' needs to move past all the '1's seen so far
                swapsFor1sThen0s += onesCount;
                zerosCount++;
            }
        }

        // Return the minimum of the two possible sorted configurations
        return (int) Math.min(swapsFor0sThen1s, swapsFor1sThen0s);
    }
}

public class MinimumBinaryArrangementSwaps {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader =
                new BufferedReader(new InputStreamReader(System.in));

        BufferedWriter bufferedWriter =
                new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int arrCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> arr = IntStream.range(0, arrCount)
                .mapToObj(i -> {
                    try {
                        return bufferedReader.readLine().trim();
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .map(Integer::parseInt)
                .collect(toList());

        int result = MinimumBinaryArrangementSwapsResult.minMoves(arr);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}