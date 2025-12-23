package comprehensive;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * The main driver class for the Markov Chain-based text generator.
 * It reads input from a text file, builds a model, and generates output
 * based on the specified generation mode.
 * 
 * @author Rahul Adhini Satheesh Babu & Ryan Hoo
 * @version April 16th, 2025
 */
public class TextGenerator {
	
	/**
     * The main method that starts the program. Takes four command-line arguments:
     * Path to the input file
     * Seed word
     * Number of words to generate
     * Generation mode: "probable", "deterministic", or "random"
     *
     * @param args command-line arguments
     * @throws IOException if file reading fails
     */
    public static void main(String[] args) throws IOException {
        String filePath = args[0];
        String seed = args[1].toLowerCase();
        int k = Integer.parseInt(args[2]);
        String mode = args[3].toLowerCase();

        String text = Files.readString(Paths.get(filePath));
        MarkovModel model = new MarkovModel();
        model.train(text);

        switch (mode) {
            case "probable":
                model.generateProbable(seed, k).forEach(System.out::println);
                break;
            case "deterministic":
                System.out.println(String.join(" ", model.generateDeterministic(seed, k)));
                break;
            case "random":
                System.out.println(String.join(" ", model.generateRandom(seed, k)));
                break;
            default:
                throw new IllegalArgumentException("Invalid generation mode");
        }
    }
}