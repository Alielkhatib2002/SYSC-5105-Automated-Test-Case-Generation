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


import static org.TestCaseGeneration.cases.Quadratic.solveQuadratic;
import static org.TestCaseGeneration.cases.QuadraticTestHelper.*;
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


        for (List<Object> pair: keySet) {
            if (pairCoverageMap.get(pair) == true) {
                continue;
            }

            List<Object> testCase = new ArrayList<>(pair);

            boolean found = false;

            for (double first : a) {

                if (pair.getFirst() != null && !pair.getFirst().equals(first)) {
                    continue;
                }

                for (double second : b) {

                    if (pair.get(1) != null && !pair.get(1).equals(second)) {
                        continue;
                    }

                    for (double third : c) {

                        if (pair.get(2) != null && !pair.get(2).equals(third)) {
                            continue;
                        }

                        ResultType resultType = getResultType(first, second, third);

                        if (pair.get(3) != null && !pair.get(3).equals(resultType)) {
                            continue;
                        }

                        //if we made it here, we have our complete test case
                        testCase.set(0, first);
                        testCase.set(1, second);
                        testCase.set(2, third);
                        testCase.set(3, resultType);

                        found = true;
                        break; //since we found the matching case, break out of ALL loops.
                    }
                    if (found) {
                        break;
                    }
                }
                if (found) {
                    break;
                }
            }

            if (!found) {
                continue;
            }

            double firstVar = (double) testCase.getFirst();
            double secondVar = (double) testCase.get(1);
            double thirdVar = (double) testCase.get(2);
            ResultType resultVar = (ResultType) testCase.get(3);

            testCaseInputs.add(Arrays.asList(firstVar, secondVar, thirdVar));

            if (order == 2) {

                if (resultVar != null) {
                    pairCoverageMap.replace(Arrays.asList(null, null, thirdVar, resultVar), true);
                    pairCoverageMap.replace(Arrays.asList(null, secondVar, null, resultVar), true);
                    pairCoverageMap.replace(Arrays.asList(firstVar, null, null, resultVar), true);
                }

                pairCoverageMap.replace(Arrays.asList(firstVar, null, thirdVar, null), true);
                pairCoverageMap.replace(Arrays.asList(null, secondVar, thirdVar, null), true);
                pairCoverageMap.replace(Arrays.asList(firstVar, secondVar, null, null), true);

            } else if (order == 3) {

                pairCoverageMap.replace(Arrays.asList(firstVar, secondVar, thirdVar, null), true);

                if (resultVar != null) {
                    pairCoverageMap.replace(Arrays.asList(firstVar, null, thirdVar, resultVar), true);
                    pairCoverageMap.replace(Arrays.asList(null, secondVar, thirdVar, resultVar), true);
                    pairCoverageMap.replace(Arrays.asList(firstVar, secondVar, null, resultVar), true);
                }
            } else if (order == 4) {
                if (resultVar != null) {
                    pairCoverageMap.replace(Arrays.asList(firstVar, secondVar, thirdVar, resultVar), true);
                }
            }
        }

        return testCaseInputs.stream().map(test -> Arguments.of(test.toArray()));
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

                    ResultType resultType = getResultType(first, second, third);
                    if (!isValidCombo(first, second, third, resultType)) {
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
                    else if (order == 4) {
                        if (resultType != null) {
                            pairs.put(Arrays.asList(first, second, third, resultType), false);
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
        if (getResultType(a, b, c) == null) {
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