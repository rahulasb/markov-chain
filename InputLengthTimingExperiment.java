package comprehensive;


import comprehensive.MarkovModel;
import timing.TimingExperiment;

/**
 * Measures training time with increasing total input length
 * but only two distinct words ("1" and "2").
 * 
 * Good for isolating performance due to text size.
 * 
 * @author Rahul
 * @version April 2025
 */
public class InputLengthTimingExperiment extends TimingExperiment {

    private static final String PROBLEM_DESC = "total word count (2 unique)";
    private static final int MIN = 1000;
    private static final int COUNT = 50;
    private static final int STEP = 2000;
    private static final int ITERS = 50;

    private String generatedText;

    public static void main(String[] args) {
        new InputLengthTimingExperiment().printResults();
    }

    public InputLengthTimingExperiment() {
        super(PROBLEM_DESC, MIN, COUNT, STEP, ITERS);
    }

    @Override
    protected void setupExperiment(int problemSize) {
        StringBuilder sb = new StringBuilder(problemSize * 2);
        for (int i = 0; i < problemSize; i++) {
            sb.append((i % 2) + 1).append(" ");
        }
        generatedText = sb.toString();
    }

    @Override
    protected void runComputation() {
        MarkovModel model = new MarkovModel();
        model.train(generatedText);
    }
}