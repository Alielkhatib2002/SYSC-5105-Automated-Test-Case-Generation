package org.TestCaseGeneration.cases.QuadraticTests;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.stream.Stream;

import static org.TestCaseGeneration.cases.Quadratic.solveQuadratic;
import static org.TestCaseGeneration.cases.QuadraticTests.QuadraticTestHelper.getResultType;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

}
