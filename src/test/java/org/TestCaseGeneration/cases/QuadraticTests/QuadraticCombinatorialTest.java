package org.TestCaseGeneration.cases.QuadraticTests;

import org.TestCaseGeneration.cases.Quadratic;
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
import static org.TestCaseGeneration.cases.QuadraticTests.QuadraticTestHelper.getResultType;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Ali El-Khatib
 * @author Hasan Al-Hasoo
 */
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


    //These represent inputs for the blocks, each one has: negative, zero, positive, invalid
    static double[] a = {-1, 0, 2, Double.NaN};
    static double[] b = {-5, 0, 8, Double.NaN};
    static double[] c = {-9, 0, 14, Double.NaN};

    //One more block, discriminant will be checked to see behaviour


    /**
     * @author Hasan Al-Hasoo
     * This function should find the pairs, and generate some stream that covers pairwise testing to be used as a
     * method source
     * @return pairwise input stream
     */
    public static Stream<Arguments> generateInputs(int order) {
        Map<List<Object>, Boolean> combos = generateCombos(order);


        Set<List<Object>> keySet = combos.keySet();
        Set<List<Double>> testCaseInputs = new LinkedHashSet<>();


        for (List<Object> pair: keySet) {
            if (combos.get(pair) == true) {
                continue;
            }

            List<Object> testCase = new ArrayList<>(pair);

            boolean found = false;

            for (double first: a) {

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

                        QuadraticTestHelper.ResultType resultType = getResultType(first, second, third);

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

            if (!found){ //we use !found so the outer loop doesnt break and we want to continue always if we made it here.
                continue;
            }

            double firstVar =  (double) testCase.getFirst();
            double secondVar = (double) testCase.get(1);
            double thirdVar =  (double) testCase.get(2);
            QuadraticTestHelper.ResultType resultVar =  (QuadraticTestHelper.ResultType) testCase.get(3);

            testCaseInputs.add(Arrays.asList(firstVar, secondVar, thirdVar));

            if (order == 2) {
                combos.replace(Arrays.asList(firstVar, secondVar, null, null), true);
                combos.replace(Arrays.asList(firstVar, null, thirdVar, null), true);
                combos.replace(Arrays.asList(null, secondVar, thirdVar, null), true);

                if (resultVar != null) {
                    combos.replace(Arrays.asList(firstVar, null, null, resultVar), true);
                    combos.replace(Arrays.asList(null, secondVar, null, resultVar), true);
                    combos.replace(Arrays.asList(null, null, thirdVar, resultVar), true);
                }
            } else if (order == 3) {

                combos.replace(Arrays.asList(firstVar, secondVar, thirdVar, null), true);

                if (resultVar != null) {
                    combos.replace(Arrays.asList(firstVar, secondVar, null, resultVar), true);
                    combos.replace(Arrays.asList(firstVar, null, thirdVar, resultVar), true);
                    combos.replace(Arrays.asList(null, secondVar, thirdVar, resultVar), true);
                }
            } else if (order == 4) {
                combos.replace(Arrays.asList(firstVar, secondVar, thirdVar, resultVar), true);
            }
        }

        return testCaseInputs.stream().map(test -> Arguments.of(test.toArray()));
    }
    /**
     * This function should find the pairs, and generate some stream that covers pairwise testing to be used as a
     * method source
     * @return pairwise input stream
     */
    public static Stream<Arguments> generatePairwiseInputs() {
        return generateInputs(2);
    }

    /**
     * Generate a set of pairs from the specified characteristics
     * @return map of pairs
     */
    private static  LinkedHashMap<List<Object>, Boolean> generateCombos(int order) {
        LinkedHashMap<List<Object>, Boolean> combos = new LinkedHashMap<>();

        for (double first : a) {
            for (double second : b) {
                for (double third : c) {

                    QuadraticTestHelper.ResultType resultType = getResultType(first, second, third);
                    if (!QuadraticTestHelper.isValidCombo(first, second, third, resultType)) {
                        continue;
                    }
                    if (order == 2) {
                        combos.put(Arrays.asList(first, second, null, null), false);
                        combos.put(Arrays.asList(first, null, third, null), false);
                        combos.put(Arrays.asList(null, second, third, null), false);

                        if (resultType != null) {
                            combos.put(Arrays.asList(first, null, null, resultType), false);
                            combos.put(Arrays.asList(null, second, null, resultType), false);
                            combos.put(Arrays.asList(null, null, third, resultType), false);
                        }
                    } else if (order == 3) {

                        combos.put(Arrays.asList(first, second, third, null), false);

                        if (resultType != null) {
                            combos.put(Arrays.asList(first, second, null, resultType), false);
                            combos.put(Arrays.asList(first, null, third, resultType), false);
                            combos.put(Arrays.asList(null, second, third, resultType), false);
                        }
                    } else if (order == 4) {
                        combos.put(Arrays.asList(first, second, third, resultType), false);
                    }

                }
            }
        }
        return combos;
    }

    /**
     * Uses the stream of inputs in a parametrized test to ensure proper functionality
     * @param a
     * @param b
     * @param c
     */
    @ParameterizedTest
    @MethodSource("generatePairwiseInputs")
    void testSolveQuadratic(double a, double b, double c) {
        if (getResultType(a, b, c) == null) {
            assertThrows(ArithmeticException.class, () -> solveQuadratic(a, b, c));
            originalOut.println("\nInput: " + a + ", " + b + ", " + c + ", output: Exception thrown");

        } else {
            solveQuadratic(a, b, c);
            Roots res = QuadraticTestHelper.extractOutputInfo(outputStream);
            originalOut.println("\nInput: " + a + ", " + b + ", " + c + ", output: " + res.toString());
            assertTrue(res.equalsWithTolerance(QuadraticTestHelper.findRoots(a, b, c)));
        }

    }

    public enum OverflowStatus {
        NO_OVERFLOW, OVERFLOW
    }

    /**
     * Testcase generator for testing the method validateInput(). Produces normal values and overflowing values of
     * all acceptable value types.
     * @return testcase stream including the input value and overflow status
     */
    static Stream<Arguments> generateValidateInputTestCases() {

        List<Arguments> testCases = new ArrayList<>();

        String[] overflowValues = {"3".repeat(999), "1.0E999", "3".repeat(999) + ".18"};
        String[] normalValues = {"25", "3.18", "1.0E20"};

        for (OverflowStatus overflowStatus : OverflowStatus.values()) {
            String[] inputValues;
            if (overflowStatus == OverflowStatus.NO_OVERFLOW) {
                inputValues = normalValues;
            }
            else {
                inputValues = overflowValues;
            }

            for (String inputs : inputValues) {
                testCases.add(Arguments.of(inputs, overflowStatus));
            }
        }

        return testCases.stream();
    }

    /**
     * @author Hasan Al-Hasoo
     * validInput() Test
     * @param input passed input numerical value to the test
     * @param overflowStatus is there an overflow or not
     */
    @ParameterizedTest
    @MethodSource("generateValidateInputTestCases")
    void testValidateInputs (String input, OverflowStatus overflowStatus){

        if (overflowStatus == OverflowStatus.OVERFLOW){
            assertThrows(ArithmeticException.class, () -> Quadratic.validateInput(input));
        }
        else{
            double actualVal = Quadratic.validateInput(input);
            double expectedVal = Double.parseDouble(input); //converts string to double

            assertEquals(expectedVal, actualVal);
        }
    }




}