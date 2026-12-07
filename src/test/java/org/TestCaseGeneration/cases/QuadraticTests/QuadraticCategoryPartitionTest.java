package org.TestCaseGeneration.cases.QuadraticTests;

import org.TestCaseGeneration.cases.Quadratic;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class QuadraticCategoryPartitionTest {

    //Enums for blocks. These are reusable for a, b, and c
    public enum SignBlock {
        POSITIVE,
        NEGATIVE,
        ZERO,
    }

    public enum NumericBlock {
        FINITE,
        NAN //I have NAN here since Double.NaN can be input into the quadratic solver
    }

    public enum Case {
        ONE_ROOT,
        TWO_ROOTS,
        COMPLEX_ROOTS,
        LINEAR,
    }

    public enum OverflowStatus {
        NO_OVERFLOW, OVERFLOW
    }


    //TODO should probably change this to a class to represent
    //                       Normal, VERY_SMALL, VERY_LARGE
    public static double[] a = {-3, 0, 2};
    public static double[] b = {-6, 0, 8};
    public static double[] c = {-5, 0, 8};

    public static double[][] inputParameters = {a, b, c};

    public static int order = 2; //Determines testing order i.e. pair-wise, third order ...

    private Map<Case, Integer> generateCasesToCover() {
        Map<Case, Integer> frequencyMap = new HashMap<>();
        for (Case c : Case.values()) {
            frequencyMap.put(c, 0);
        }
        return frequencyMap;
    }

    private Case findCase(double a, double b, double c){
        if (Double.isNaN(a) || Double.isNaN(b) || Double.isNaN(c)) {
            return null;
        }

        if (a == 0) {
            return Case.LINEAR;
        }
        double discriminant = (b * b) - (4 * a * c);

        if (discriminant == 0) {
            return Case.ONE_ROOT;
        }

        if (discriminant < 0) {
            return Case.COMPLEX_ROOTS;
        }

        return Case.TWO_ROOTS;
    }


    double generateActualValue(SignBlock sign, NumericBlock numeric, double[] characteristicArray) {
        if (!isValidCombination(sign, numeric)) {
            throw new IllegalArgumentException("Block combination is invalid");
        }

        if (numeric == NumericBlock.NAN) {
            return Double.NaN;
        }

        if (sign == SignBlock.ZERO) {
            return 0;
        }

        double val = 0;


        if (sign == SignBlock.NEGATIVE) {
            val = characteristicArray[0];
        } else if (sign == SignBlock.ZERO) {
            val = characteristicArray[1];
        } if (sign == SignBlock.POSITIVE) {
            val = characteristicArray[2];
        }

        return val;

    }
    private boolean isValidCombination(SignBlock sign, NumericBlock numeric) {
        if (numeric == null) {
            return false;
        }
        if (numeric == NumericBlock.NAN) {
            if (sign != null) {
                return false;
            }
        }

        return true;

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
