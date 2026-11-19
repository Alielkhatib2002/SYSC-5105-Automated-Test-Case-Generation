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

        int[] indexes = new int[inputParameters.length];


        for (List<Double> pair: keySet) {
            if (pairCoverageMap.get(pair) == 1) {
                continue;
            }

            List<Double> testCase = new ArrayList<>(pair);

            for (int i = 0; i < testCase.size(); i++) {
                if (testCase.get(i) == null) {
                    double[] param = inputParameters[i];

                    testCase.set(i, param[indexes[i] % param.length]);
                    indexes[i]++;
                }
            }
            testCaseInputs.add(testCase);

            for (List<Double> pair2: keySet) {
                boolean match = true;
                for (int i = 0; i < pair2.size(); i++) {
                    if (pair2.get(i) != null && !pair2.get(i).equals(testCase.get(i))) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    pairCoverageMap.put(pair2, 1);
                }
            }

        }

        return testCaseInputs.stream().map(testCase -> Arguments.of(testCase.toArray()));


    }

    /**
     * Generate a set of pairs from the specified characteristics
     * @return set of pairs
     */
    private static  HashMap<List<Double>, Integer> generatePairs() {

        HashMap<List<Double>, Integer> pairs = new HashMap<>();

        List<List<Double>> combos = new ArrayList<>();
        combos.add(new ArrayList<>());

        for (double[] param: inputParameters) {
            List<List<Double>> newCombos = new ArrayList<>();
            for (List<Double> combo: combos) {
                List<Double> exclude = new ArrayList<>(combo);
                exclude.add(null);
                newCombos.add(exclude);

                for (double val: param) {
                    List<Double> include = new ArrayList<>(combo);
                    include.add(val);
                    newCombos.add(include);
                }

            }
            combos = newCombos;
        }

        for (List<Double> combo: combos) {
            int chosen = 0;
            for (Double val: combo) {
                if (val != null) {
                    chosen++;
                }
            }
            //This extends to other orders for step 3, i.e. order 3
            if (chosen == order) {
                pairs.put(combo, 0);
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
                Double.isNaN(c) ||
                4 * a * c == 0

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