import java.util.concurrent.Callable;

import models.Results;

public class BenchMarking {
    public static Results medir_tiempo(Callable<Void> func, int size, String functionName) {
        try {
            long startTime = System.nanoTime();
            func.call();
            long endTime = System.nanoTime();

            double timeElapsed = (endTime - startTime) / 1_000_000_000.0;

            return new Results(size, functionName, timeElapsed);
        } catch (Exception e) {
            throw new RuntimeException("Error measuring time: " + functionName, e);
        }
    }
}