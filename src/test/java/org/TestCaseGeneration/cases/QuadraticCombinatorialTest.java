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
import static org.TestCaseGeneration.cases.QuadraticTestHelper.extractOutputInfo;
import static org.TestCaseGeneration.cases.QuadraticTestHelper.findRoots;
import static org.junit.jupiter.api.Assertions.*;

import org.apache.commons.numbers.complex.Complex;


class QuadraticCombinatorialTest {

    public enum Sign{
        POSITIVE,
        NEGATIVE,
        ZERO,
    }

    public enum Numeric {
        FINITE,
        NAN //I have NAN here since Double.NaN can be input into the quadratic solver
    }

    public enum ResultType {
        ONE_ROOT,
        TWO_ROOTS,
        COMPLEX_ROOTS,
    }

    private static  ByteArrayOutputStream outputStream;
    private static PrintStream originalOut;

    @BeforeEach
    public void setUp() {
        originalOut = System.out;
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

    }

    @AfterEach
    public void restoreSystemOut() {
        System.setOut(originalOut);
    }


    static double[] a = {-1, 0, 1, Double.NaN};
    static double[] b = {-5, 0, 8, Double.NaN};
    static double[] c = {-9, 0, 5, Double.NaN};

    public static double[][] inputParameters = {a, b, c};

    //Minimum 2
    public static int order = 2; //represents whether the generated pairs should be pair-wise or higher order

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
        if (a == 0 ||
                Double.isNaN(a) ||
                Double.isNaN(b) ||
                Double.isNaN(c)

        ) {
            assertThrows(ArithmeticException.class, () -> solveQuadratic(a, b, c));
            originalOut.println("\nInput: " + a + ", " + b + ", " + c + ", output: Exception thrown");

        } else {
            solveQuadratic(a, b, c);
            Roots res = extractOutputInfo(outputStream);
            originalOut.println("\nInput: " + a + ", " + b + ", " + c + ", output: " + res.toString());
            assertTrue(res.equalsWithTolerance(findRoots(a, b, c)));
        }

    }


}