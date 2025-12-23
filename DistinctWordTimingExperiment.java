package comprehensive;

import comprehensive.MarkovModel;
import timing.TimingExperiment;

import java.util.ArrayList;

/**
 * Measures training time as number of distinct words increases.
 * Uses sequences like: "1 2 3 4 5 ... n"
 * 
 * @author Rahul
 * @version April 2025
 */
public class DistinctWordTimingExperiment extends TimingExperiment {

    private static final String PROBLEM_DESC = "distinct word count";
    private static final int MIN = 500;
    private static final int COUNT = 50;
    private static final int STEP = 2000;
    private static final int ITERS = 50;

    private String generatedText;

    public static void main(String[] args) {
        new DistinctWordTimingExperiment().printResults();
    }

    public DistinctWordTimingExperiment() {
        super(PROBLEM_DESC, MIN, COUNT, STEP, ITERS);
    }

    @Override
    protected void setupExperiment(int problemSize) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < problemSize; i++) {
            sb.append(i).append(" ");
        }
        generatedText = sb.toString();
    }

    @Override
    protected void runComputation() {
        MarkovModel model = new MarkovModel();
        model.train(generatedText);
    }
}