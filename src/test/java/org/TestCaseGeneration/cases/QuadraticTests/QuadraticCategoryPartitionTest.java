package org.TestCaseGeneration.cases.QuadraticTests;

import java.util.HashMap;
import java.util.Map;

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
}
