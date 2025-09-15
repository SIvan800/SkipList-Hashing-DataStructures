import java.util.Collections;
import java.util.Random;

public class HashingExperimentUtils {
    final private static int k = 16;
    final private static int NUM_OPERATIONS = 100000;
    final private static int WARMUP_ROUNDS = 10000;
    final private static int MEASUREMENT_ROUNDS = 1000;

    public static double[] measureInsertionsProbing() {
        double[] measurements = new double[MEASUREMENT_ROUNDS];
        HashFactory<Integer> hashFactory = new ModularHash(); // Correct instantiation
        ProbingHashTable<Integer, Integer> hashTable = new ProbingHashTable<>(hashFactory, k, 0.75);
        Random random = new Random();

        // Warmup phase
        for (int i = 0; i < WARMUP_ROUNDS; i++) {
            int key = random.nextInt();
            hashTable.insert(key, key);
        }

        // Measurement phase
        for (int i = 0; i < MEASUREMENT_ROUNDS; i++) {
            int key = random.nextInt();
            long startTime = System.nanoTime();
            hashTable.insert(key, key);
            long endTime = System.nanoTime();
            measurements[i] = (endTime - startTime) / 1000.0; // Convert to microseconds
        }

        return measurements;
    }

    public static double[] measureSearchesProbing() {
        double[] measurements = new double[MEASUREMENT_ROUNDS];
        HashFactory<Integer> hashFactory = new ModularHash(); // Correct instantiation
        ProbingHashTable<Integer, Integer> hashTable = new ProbingHashTable<>(hashFactory, k, 0.75);
        Random random = new Random();

        // Insert elements first
        for (int i = 0; i < NUM_OPERATIONS; i++) {
            int key = random.nextInt();
            hashTable.insert(key, key);
        }

        // Warmup phase
        for (int i = 0; i < WARMUP_ROUNDS; i++) {
            int key = random.nextInt();
            hashTable.search(key);
        }

        // Measurement phase
        for (int i = 0; i < MEASUREMENT_ROUNDS; i++) {
            int key = random.nextInt();
            long startTime = System.nanoTime();
            hashTable.search(key);
            long endTime = System.nanoTime();
            measurements[i] = (endTime - startTime) / 1000.0; // Convert to microseconds
        }

        return measurements;
    }

    public static double[] measureInsertionsChaining() {
        double[] measurements = new double[MEASUREMENT_ROUNDS];
        HashFactory<Integer> hashFactory = new ModularHash(); // Correct instantiation
        ChainedHashTable<Integer, Integer> hashTable = new ChainedHashTable<>(hashFactory, k, 2.0);
        Random random = new Random();

        // Warmup phase
        for (int i = 0; i < WARMUP_ROUNDS; i++) {
            int key = random.nextInt();
            hashTable.insert(key, key);
        }

        // Measurement phase
        for (int i = 0; i < MEASUREMENT_ROUNDS; i++) {
            int key = random.nextInt();
            long startTime = System.nanoTime();
            hashTable.insert(key, key);
            long endTime = System.nanoTime();
            measurements[i] = (endTime - startTime) / 1000.0; // Convert to microseconds
        }

        return measurements;
    }

    public static double[] measureSearchesChaining() {
        double[] measurements = new double[MEASUREMENT_ROUNDS];
        HashFactory<Integer> hashFactory = new ModularHash(); // Correct instantiation
        ChainedHashTable<Integer, Integer> hashTable = new ChainedHashTable<>(hashFactory, k, 2.0);
        Random random = new Random();

        // Insert elements first
        for (int i = 0; i < NUM_OPERATIONS; i++) {
            int key = random.nextInt();
            hashTable.insert(key, key);
        }

        // Warmup phase
        for (int i = 0; i < WARMUP_ROUNDS; i++) {
            int key = random.nextInt();
            hashTable.search(key);
        }

        // Measurement phase
        for (int i = 0; i < MEASUREMENT_ROUNDS; i++) {
            int key = random.nextInt();
            long startTime = System.nanoTime();
            hashTable.search(key);
            long endTime = System.nanoTime();
            measurements[i] = (endTime - startTime) / 1000.0; // Convert to microseconds
        }

        return measurements;
    }
}