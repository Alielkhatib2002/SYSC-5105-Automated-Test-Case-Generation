package org.TestCaseGeneration.cases;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

class QuadraticCombinatorialTest {

    double[] a = {-1, 1}; // Blocks: Negative, Positive, Zero [Error]
    int[] b = {-5, 0, 8}; // Blocks: Negative, Positive, Zero [Error]
    int[] c = {-9, 0, 5}; // Blocks: Negative, Positive, Zero [Error]

    /**
     * This function should find the pairs, and generate some stream that covers pairwise testing to be used as a
     * method source
     * @return pairwise input stream
     */
    public static Stream<Arguments> generatePairwiseInputs() {

    }

    @ParameterizedTest
    @MethodSource("generatePairwiseInputs")
    void solveQuadratic() {

    }
}