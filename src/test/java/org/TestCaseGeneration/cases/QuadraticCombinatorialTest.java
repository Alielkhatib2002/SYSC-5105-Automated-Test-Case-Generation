package org.TestCaseGeneration.cases;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.*;
import java.util.stream.Stream;


import static java.lang.IO.print;
import static org.TestCaseGeneration.cases.Quadratic.solveQuadratic;

class QuadraticCombinatorialTest {

    private static final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void restoreSystemOut() {
        System.setOut(originalOut);
    }


    static double[] a = {-1, 1}; // Blocks: Negative, Positive, Zero [Error]
    static double[] b = {-5, 0, 8}; // Blocks: Negative, Positive, Zero [Error]
    static double[] c = {-9, 0, 5}; // Blocks: Negative, Positive, Zero [Error]

    /**
     * This function should find the pairs, and generate some stream that covers pairwise testing to be used as a
     * method source
     * @return pairwise input stream
     */
    public static Stream<Arguments> generatePairwiseInputs() {
        Map<List<Double>, Integer> pairCoverageMap = generatePairs();

        Set<List<Double>> keySet = pairCoverageMap.keySet();
        Set<List<Double>> testCaseInputs = new HashSet<>();

        int aIndex = 0;
        int bIndex = 0;
        int cIndex = 0;


        for (List<Double> pair: keySet) {
            if (pairCoverageMap.get(pair) == 1) {
                continue;
            }

            List<Double> testCase = new ArrayList<>(pair);

            // Fill null case
            if (testCase.get(0) == null) {
                testCase.set(0, a[aIndex % a.length]);
                aIndex++;
            } else if (testCase.get(1) == null) {
                testCase.set(1, b[bIndex % b.length]);
                bIndex++;
            } else if (testCase.get(2) == null) {
                testCase.set(2, c[cIndex % c.length]);
                cIndex++;
            }

            testCaseInputs.add(testCase);

            Double aValue = testCase.get(0);
            Double bValue = testCase.get(1);
            Double cValue = testCase.get(2);

            pairCoverageMap.put(Arrays.asList(aValue, bValue, null), 1);
            pairCoverageMap.put(Arrays.asList(aValue, null, cValue), 1);
            pairCoverageMap.put(Arrays.asList(null, bValue, cValue), 1);


        }

        return testCaseInputs.stream().map(testCase -> Arguments.of(testCase.toArray()));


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

    @ParameterizedTest
    @MethodSource("generatePairwiseInputs")
    void testSolveQuadratic(double a, double b, double c) {
        solveQuadratic(a, b, c);
        extractOutputInfo();

    }

    public static String extractOutputInfo() {
        String[] res = outputStream.toString().split("\n");
        String[] x1 = res[0].split("=")[1].trim().split(" ");
        String[] x2 = res[1].split("=")[1].trim().split(" ");

        String x1Real = x1[0];
        String x2Real = x2[0];

        Double x1Imagine = Double.parseDouble(x1[2].replace("i", ""));
        Double x2Imagine = Double.parseDouble(x2[2].replace("i", ""));

        int x1ImagineSign = x1[1].equals("-")    ? -1: 1;
        int x2ImagineSign = x2[1].equals("-") ? -1: 1;

        x1Imagine *= x1ImagineSign;
        x2Imagine *= x2ImagineSign;

        return "";
    }
}