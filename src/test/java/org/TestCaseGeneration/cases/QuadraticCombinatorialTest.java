package org.TestCaseGeneration.cases;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

class QuadraticCombinatorialTest {

    static double[] a = {-1, 1}; // Blocks: Negative, Positive, Zero [Error]
    static double[] b = {-5, 0, 8}; // Blocks: Negative, Positive, Zero [Error]
    static double[] c = {-9, 0, 5}; // Blocks: Negative, Positive, Zero [Error]

    /**
     * This function should find the pairs, and generate some stream that covers pairwise testing to be used as a
     * method source
     * @return pairwise input stream
     */
    public static Stream<Arguments> generatePairwiseInputs() {
        Set<List<Double>> setOfPairs = generatePairs();

        return null;
    }

    /**
     * Generate a set of pairs from the specified characteristics
     * @return set of pairs
     */
    private static  HashMap<List<Double>, Integer> generatePairs() {

        HashMap<List<Double>, Integer> pairs = new HashMap<>();

        for (double first: a){
            for (double second: b){
                pairs.put(Arrays.asList(first,second, null), 0);
            }
        }

        for (double first: a){
            for (double second: c){
                pairs.put(Arrays.asList(first, null ,second), 0);
            }
        }

        for (double first: b){
            for (double second: c){
                pairs.put(Arrays.asList(null, first,second), 0);
            }
        }

        return pairs;
    }

    private static

    @ParameterizedTest
    @MethodSource("generatePairwiseInputs")
    void solveQuadratic() {

    }
}