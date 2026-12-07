package org.TestCaseGeneration.cases.QuadraticTests;


import org.TestCaseGeneration.cases.Quadratic;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.TestCaseGeneration.cases.Quadratic.solveQuadratic;
import static org.TestCaseGeneration.cases.QuadraticTests.QuadraticTestHelper.getResultType;
import static org.junit.jupiter.api.Assertions.*;

public class QuadraticCategoryPartitionTest {

    private static ByteArrayOutputStream outputStream;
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

    public static Stream<Arguments> generateCategoryPartitionInput(){
        return QuadraticCombinatorialTest.generateInputs(4);
    }

    /**
     * Uses the stream of inputs in a parametrized test to ensure proper functionality
     * @param a
     * @param b
     * @param c
     */
    @ParameterizedTest
    @MethodSource("generateCategoryPartitionInput")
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
