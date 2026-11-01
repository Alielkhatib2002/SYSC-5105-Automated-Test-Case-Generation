package org.TestCaseGeneration.cases;
//

public class QuadraticCategoryPartitionTest {

    //Enums for blocks. These are reusable for a, b, and c
    public enum SignBlock {
        POSITIVE,
        NEGATIVE,
        ZERO,
    }

    // Checking for magnitude, since it is useful to check numbers very close to zero and numbers close to inf and -inf
    public enum MagnitudeBlock {
        ZERO,
        NORMAL,
        VERY_SMALL,
        VERY_LARGE //Large magnitude including inf
    }

    public enum NumericBlock {
        FINITE,
        POST_INF,
        NEG_INF,
        NAN //I have NAN here since Double.NaN can be input into the quadratic solver
    }


    //TODO should probably change this to a class to represent
    //                       Normal, VERY_SMALL, VERY_LARGE
    public static double[] a = {2.0, 0.0001, 9999999999.0};
    public static double[] b = {3.0, 0.0002, 1232133123.0};
    public static double[] c = {4.0, 0.0001, 5432532453.0};


    double generateActualValue(SignBlock sign, MagnitudeBlock mag, NumericBlock numeric, double[] characteristicArray) {
        if (!isValidCombination(sign, mag, numeric)) {
            throw new IllegalArgumentException("Block combination is invalid");
        }

        if (numeric == NumericBlock.NAN) {
            return Double.NaN;
        }

        if (numeric == NumericBlock.NEG_INF) {
            return Double.NEGATIVE_INFINITY;
        }

        if (numeric == NumericBlock.POST_INF) {
            return Double.POSITIVE_INFINITY;
        }

        if (sign == SignBlock.ZERO) {
            return 0;
        }

        double val = 0;

        if (mag == MagnitudeBlock.NORMAL) {
            val = characteristicArray[0];
        } else if (mag == MagnitudeBlock.VERY_SMALL) {
            val = characteristicArray[1];
        } else if (mag == MagnitudeBlock.VERY_LARGE) {
            val = characteristicArray[2];
        }

        if (sign == SignBlock.NEGATIVE) {
            val = -val;
        }

        return val;

    }
    private boolean isValidCombination(SignBlock sign, MagnitudeBlock magnitude, NumericBlock numeric) {
        if (numeric == null) {
            return false;
        }
        if (numeric == NumericBlock.NAN) {
            if (magnitude != null || sign != null) {
                return false;
            }
        }

        if (numeric == NumericBlock.FINITE) {
            if (sign == null || magnitude == null) {
                return false;
            }
            if (sign == SignBlock.ZERO && magnitude != MagnitudeBlock.ZERO) {
                return false;
            }

            if (magnitude == MagnitudeBlock.ZERO && sign != SignBlock.ZERO) {
                return false;
            }

        }

        if (numeric == NumericBlock.POST_INF) {
            if (sign != SignBlock.POSITIVE || magnitude != MagnitudeBlock.VERY_LARGE) {
                return false;
            }
        }

        if (numeric == NumericBlock.NEG_INF) {
            if (sign != SignBlock.NEGATIVE || magnitude != MagnitudeBlock.VERY_LARGE) {
                return false;
            }
        }

        return true;

    }
}
