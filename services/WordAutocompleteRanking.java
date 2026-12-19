package services;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WordAutocompleteRanking {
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

        String next() throws IOException {
            int c;
            do {
                c = read();
            } while (c <= ' ' && c != -1);

            StringBuilder result = new StringBuilder();
            while (c > ' ') {
                result.append((char) c);
                c = read();
            }
            return result.toString();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }

    private static class Word {
        final String text;
        final long frequency;
        final long transitionScore;
        int selections;

        Word(String text, long frequency, long transitionScore) {
            this.text = text;
            this.frequency = frequency;
            this.transitionScore = transitionScore;
        }

        long score(int historyBonus) {
            return frequency + transitionScore + (long) selections * historyBonus;
        }
    }

    private static int pairKey(char first, char second) {
        return (first - 'a') * 26 + (second - 'a');
    }

    private static int tripletKey(char first, char second, char third) {
        return (first - 'a') * 26 * 26
                + (second - 'a') * 26
                + (third - 'a');
    }

    private static long transitionScore(
            String word,
            Map<Integer, Integer> pairWeights,
            Map<Integer, Integer> tripletWeights) {
        long score = 0;

        for (int i = 0; i + 1 < word.length(); i++) {
            score += pairWeights.getOrDefault(
                    pairKey(word.charAt(i), word.charAt(i + 1)), 0);
        }

        for (int i = 0; i + 2 < word.length(); i++) {
            score += tripletWeights.getOrDefault(
                    tripletKey(word.charAt(i), word.charAt(i + 1), word.charAt(i + 2)),
                    0);
        }

        return score;
    }

    public static void main(String[] args) throws Exception {
        FastScanner scanner = new FastScanner();

        int dictionarySize = scanner.nextInt();
        int pairCount = scanner.nextInt();
        int tripletCount = scanner.nextInt();
        int operationCount = scanner.nextInt();
        int limit = scanner.nextInt();
        int historyBonus = scanner.nextInt();

        List<String[]> dictionaryInput = new ArrayList<>();
        for (int i = 0; i < dictionarySize; i++) {
            dictionaryInput.add(new String[]{scanner.next(), scanner.next()});
        }

        Map<Integer, Integer> pairWeights = new HashMap<>();
        for (int i = 0; i < pairCount; i++) {
            char first = scanner.next().charAt(0);
            char second = scanner.next().charAt(0);
            int weight = scanner.nextInt();
            pairWeights.put(pairKey(first, second), weight);
        }

        Map<Integer, Integer> tripletWeights = new HashMap<>();
        for (int i = 0; i < tripletCount; i++) {
            char first = scanner.next().charAt(0);
            char second = scanner.next().charAt(0);
            char third = scanner.next().charAt(0);
            int weight = scanner.nextInt();
            tripletWeights.put(tripletKey(first, second, third), weight);
        }

        List<Word> words = new ArrayList<>();
        Map<String, Word> byText = new HashMap<>();

        for (String[] entry : dictionaryInput) {
            String text = entry[0];
            long frequency = Long.parseLong(entry[1]);
            Word word = new Word(
                    text,
                    frequency,
                    transitionScore(text, pairWeights, tripletWeights));
            words.add(word);
            byText.put(text, word);
        }

        StringBuilder output = new StringBuilder();

        for (int operation = 0; operation < operationCount; operation++) {
            String command = scanner.next();

            if (command.equals("SELECT")) {
                Word selected = byText.get(scanner.next());
                selected.selections++;
                continue;
            }

            String prefix = scanner.next();
            List<Word> matches = new ArrayList<>();
            for (Word word : words) {
                if (word.text.startsWith(prefix)) {
                    matches.add(word);
                }
            }

            output.append(matches.size()).append('\n');

            matches.sort(Comparator
                    .comparingLong((Word word) -> word.score(historyBonus))
                    .reversed()
                    .thenComparing(word -> word.text));

            for (int i = 0; i < Math.min(limit, matches.size()); i++) {
                Word word = matches.get(i);
                output.append(word.text)
                        .append(' ')
                        .append(word.score(historyBonus))
                        .append('\n');
            }
        }

        System.out.print(output);
    }
}
