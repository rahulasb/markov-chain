package comprehensive;

import java.util.*;
import java.util.regex.*;

/**
 * The MarkovModel class builds and uses a simple word-level Markov chain
 * to generate text that mimics the input file's structure.
 * 
 * @author Rahul Adhini Satheesh Babu & Ryan Hoo
 * @version April 16th, 2025
 */
public class MarkovModel {
    private final Map<String, WordStats> wordMap = new HashMap<>();
    private static final Pattern wordPattern = Pattern.compile("[a-z0-9_']+");

    /**
     * Trains the model by analyzing input text and collecting word transitions.
     *
     * @param text the raw input text
     */
    public void train(String text) {
        List<String> words = extractWords(text.toLowerCase());
        for (int i = 0; i < words.size() - 1; i++) {
            String current = words.get(i);
            String next = words.get(i + 1);
            wordMap.computeIfAbsent(current, k -> new WordStats()).addNextWord(next);
        }
    }

    /**
     * Generates the top k most probable next words after the given seed.
     *
     * @param seed the starting word
     * @param k    the number of probable words to return
     * @return a list of up to k next words sorted by descending probability
     */
    public List<String> generateProbable(String seed, int k) {
        WordStats stats = wordMap.get(seed);
        if (stats == null) return Collections.emptyList();
        return stats.getTopKProbable(k);
    }

    /**
     * Generates a deterministic sequence of k words using the most probable transitions.
     * Loops back to the seed word if a dead-end is reached.
     *
     * @param seed the seed word
     * @param k the number of words to generate
     * @return a list of k deterministically chosen words
     */
    public List<String> generateDeterministic(String seed, int k) {
        List<String> result = new ArrayList<>();
        String current = seed;
        for (int i = 0; i < k; i++) {
            result.add(current);
            WordStats stats = wordMap.get(current);
            if (stats == null || stats.getMostProbable() == null)
                current = seed;
            else
                current = stats.getMostProbable();
        }
        return result;
    }

    /**
     * Generates a random sequence of k words using weighted probabilities.
     * Loops back to the seed word if a dead-end is reached.
     *
     * @param seed the seed word
     * @param k    the number of words to generate
     * @return a list of k randomly chosen words
     */
    public List<String> generateRandom(String seed, int k) {
        List<String> result = new ArrayList<>();
        String current = seed;
        Random rand = new Random();
        for (int i = 0; i < k; i++) {
            result.add(current);
            WordStats stats = wordMap.get(current);
            if (stats == null || stats.isEmpty())
                current = seed;
            else
                current = stats.getRandomNext(rand);
        }
        return result;
    }

    /**
     * Extracts and filters words from input text using regex.
     *
     * @param text the raw text
     * @return a list of valid words
     */
    private List<String> extractWords(String text) {
        List<String> words = new ArrayList<>();
        Matcher matcher = wordPattern.matcher(text);
        while (matcher.find()) {
            String word = matcher.group();
            if (!word.isEmpty()) words.add(word);
        }
        return words;
    }
}