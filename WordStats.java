package comprehensive;

import java.util.*;

/**
 * Stores frequency statistics about which words follow a particular word.
 * Provides methods for deterministic, probabilistic, and random selection of next words.
 * 
 * @author Rahul Adhini Satheesh Babu & Ryan Hoo
 * @version April 16th, 2025
 */
public class WordStats {
    private final Map<String, Integer> nextWordCounts = new HashMap<>();
    private int totalCount = 0;

    /**
     * Adds or increments the count for a word that follows the current word.
     *
     * @param word the word that follows
     */
    public void addNextWord(String word) {
        nextWordCounts.put(word, nextWordCounts.getOrDefault(word, 0) + 1);
        totalCount++;
    }

    /**
     * Checks whether there are any next words recorded.
     *
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return nextWordCounts.isEmpty();
    }

    /**
     * Returns a list of the k most probable next words, sorted by frequency,
     * breaking ties lexicographically.
     *
     * @param k the number of words to return
     * @return a list of up to k probable words
     */
    public List<String> getTopKProbable(int k) {
        PriorityQueue<Map.Entry<String, Integer>> pq = new PriorityQueue<>((a, b) -> {
            int cmp = Integer.compare(b.getValue(), a.getValue());
            return (cmp != 0) ? cmp : a.getKey().compareTo(b.getKey());
        });
        pq.addAll(nextWordCounts.entrySet());

        List<String> result = new ArrayList<>();
        while (k-- > 0 && !pq.isEmpty()) {
            result.add(pq.poll().getKey());
        }
        return result;
    }

    /**
     * Returns the single most frequent next word.
     * Breaks ties by reverse lexicographical order.
     *
     * @return the most probable next word or null if none exist
     */
    public String getMostProbable() {
        return nextWordCounts.entrySet()
                .stream()
                .max((a, b) -> {
                    int cmp = Integer.compare(a.getValue(), b.getValue());
                    return (cmp != 0) ? cmp : -a.getKey().compareTo(b.getKey());
                })
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    /**
     * Returns a next word chosen at random, weighted by observed frequencies.
     *
     * @param rand the Random object used for selection
     * @return a randomly chosen next word
     */
    public String getRandomNext(Random rand) {
        int r = rand.nextInt(totalCount);
        int sum = 0;
        for (Map.Entry<String, Integer> entry : nextWordCounts.entrySet()) {
            sum += entry.getValue();
            if (r < sum) {
                return entry.getKey();
            }
        }
        return null; 
    }
}