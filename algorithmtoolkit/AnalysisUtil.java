package algorithmtoolkit;

/**
 * Utility class providing algorithm benchmarking.
 */
public class AnalysisUtil {

    /**
     * Benchmark any runnable block of code.
     *
     * @param task Runnable algorithm
     * @return execution time in milliseconds
     */
    public static long timeAlgorithm(Runnable task) {
        long start = System.nanoTime();
        task.run();
        long end = System.nanoTime();
        return (end - start) / 1_000_000;  // ms
    }
}
