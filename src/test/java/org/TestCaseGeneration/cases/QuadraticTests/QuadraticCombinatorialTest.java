package org.TestCaseGeneration.cases.QuadraticTests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.*;
import java.util.stream.Stream;

import static org.TestCaseGeneration.cases.Quadratic.solveQuadratic;
import static org.junit.jupiter.api.Assertions.*;


class QuadraticCombinatorialTest {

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
    public static int order = 3; //represents whether the generated pairs should be pair-wise or higher order

    /**
     * This function should find the pairs, and generate some stream that covers pairwise testing to be used as a
     * method source
     * @return pairwise input stream
     */
    public static Stream<Arguments> generatePairwiseInputs() {
        Map<List<Object>, Boolean> pairCoverageMap = generateCombos();


        Set<List<Object>> keySet = pairCoverageMap.keySet();
        Set<List<Double>> testCaseInputs = new HashSet<>();

        int aIndex = 0;
        int bIndex = 0;
        int cIndex = 0;


        for (List<Object> pair: keySet) {
            if (pairCoverageMap.get(pair) == true) {
                continue;
            }

            List<Object> testCase = new ArrayList<>(pair);



        }


        return testCaseInputs.stream().map(testCase -> Arguments.of(testCase.toArray()));


    }

    /**
     * Generate a set of pairs from the specified characteristics
     * @return set of pairs
     */
    private static  HashMap<List<Object>, Boolean> generateCombos() {
        HashMap<List<Object>, Boolean> pairs = new HashMap<>();

        for (double first : a) {
            for (double second : b) {
                for (double third : c) {

                    QuadraticTestHelper.ResultType resultType = QuadraticTestHelper.getResultType(first, second, third);
                    if (!QuadraticTestHelper.isValidCombo(first, second, third, resultType)) {
                        continue;
                    }
                    if (order == 2) {
                        pairs.put(Arrays.asList(first, second, null, null), false);
                        pairs.put(Arrays.asList(first, null, third, null), false);
                        pairs.put(Arrays.asList(null, second, third, null), false);

                        if (resultType != null) {
                            pairs.put(Arrays.asList(first, null, null, resultType), false);
                            pairs.put(Arrays.asList(null, second, null, resultType), false);
                            pairs.put(Arrays.asList(null, null, third, resultType), false);
                        }
                    } else if (order == 3) {

                        pairs.put(Arrays.asList(first, second, third, null), false);

                        if (resultType != null) {
                            pairs.put(Arrays.asList(first, second, null, resultType), false);
                            pairs.put(Arrays.asList(first, null, third, resultType), false);
                            pairs.put(Arrays.asList(null, second, third, resultType), false);
                        }
                    }

                }
            }
        }
        return pairs;
    }

    @ParameterizedTest
    @MethodSource("generatePairwiseInputs")
    void testSolveQuadratic(double a, double b, double c) {
        if (QuadraticTestHelper.getResultType(a, b, c) == null) {
            assertThrows(ArithmeticException.class, () -> solveQuadratic(a, b, c));
            originalOut.println("\nInput: " + a + ", " + b + ", " + c + ", output: Exception thrown");

        } else {
            solveQuadratic(a, b, c);
            Roots res = QuadraticTestHelper.extractOutputInfo(outputStream);
            originalOut.println("\nInput: " + a + ", " + b + ", " + c + ", output: " + res.toString());
            assertTrue(res.equalsWithTolerance(QuadraticTestHelper.findRoots(a, b, c)));
        }

    }




}