package org.TestCaseGeneration.cases.QuadraticTests;

import java.io.ByteArrayOutputStream;
import org.apache.commons.numbers.complex.Complex;

/**
 * @author Ali El-Khatib
 * @author Hasan Al-Hasoo
 */
public class QuadraticTestHelper {

    public enum ResultType {
        ONE_ROOT,
        TWO_ROOTS,
        COMPLEX_ROOTS,
    }


    // AI Declaration: AI was used to discover the Complex numbers and some of its methods. It was only used for this function
    // We did not copy and paste the methods, but we did use it to help understand some documentation as it provided support
    // for imaginary numbers

    /**
     * A quadratic solver which finds the roots
     * @param a
     * @param b
     * @param c
     * @return the roots from the quadratic function
     */
    public static Roots findRoots(double a, double b, double c) {
        double discriminant = b*b - 4 * a * c;

        Complex root1 = Complex.ofCartesian(discriminant, 0).sqrt()
                .add(Complex.ofCartesian(-b, 0))
                .divide(2 * a);

        Complex root2 = Complex.ofCartesian(discriminant, 0).sqrt().negate()
                .add(Complex.ofCartesian(-b, 0))
                .divide(2 * a);

        return new Roots(root1.getReal(), root1.getImaginary(), root2.getReal(), root2.getImaginary());

    }

    /**
     * Extracts the root values from the output of quadratic  solver. It trims everything other than the values
     * @param outputStream the output from calling the quadratic solver
     * @return the root values
     */
    public static Roots extractOutputInfo(ByteArrayOutputStream outputStream) {
        String outputString = outputStream.toString().trim();
        if (outputString.isEmpty()) {
            return null;
        }
        String[] res = outputString.split("\n");

        double r; // Only for 1 root
        double r1Real = 0;
        double r2Real = 0;
        double r1Imagine = 0;
        double r2Imagine = 0;

        if (res.length == 2) { // 2 roots
            String[] r1 = res[0].split("=")[1].trim().split(" ");
            String[] r2 = res[1].split("=")[1].trim().split(" ");

            if (res[0].contains("i")) {
                if (r1.length == 3) { //This case includes if it is real +- imaginary
                    r1Real = Double.parseDouble(r1[0]);
                    r2Real = Double.parseDouble(r2[0]);


                    String r1Num = r1[2].replace("i", "").replace("--", "");
                    if (r1Num.isEmpty() || r1Num.equals("+")) {
                        r1Imagine = 1;
                    } else if (r1Num.equals("-")) {
                        r1Imagine = -1;
                    } else {
                        r1Imagine = Double.parseDouble(r1Num);
                    }

                    String r2Num = r2[2].replace("i", "").replace("--", "");;
                    if (r2Num.isEmpty() || r2Num.equals("+")) {
                        r2Imagine = 1;
                    } else if (r2Num.equals("-")) {
                        r2Imagine = -1;
                    } else {
                        r2Imagine = Double.parseDouble(r2Num);
                    }

                    int x1ImagineSign = r1[1].equals("-") ? -1: 1;
                    int x2ImagineSign = r2[1].equals("-") ? -1: 1;

                    r1Imagine *= x1ImagineSign;
                    r2Imagine *= x2ImagineSign;

                } else {
                    String r1Num = r1[0].replace("i", "").replace("--", "");
                    if (r1Num.isEmpty() || r1Num.equals("+")) {
                        r1Imagine = 1;
                    } else if (r1Num.equals("-")) {
                        r1Imagine = -1;
                    } else {
                        r1Imagine = Double.parseDouble(r1Num);
                    }

                    String r2Num = r2[0].replace("i", "").replace("--", "");
                    if (r2Num.isEmpty() || r2Num.equals("+")) {
                        r2Imagine = 1;
                    } else if (r2Num.equals("-")) {
                        r2Imagine = -1;
                    } else {
                        r2Imagine = Double.parseDouble(r2Num);
                    }
                }



            } else {
                r1Real = Double.parseDouble(r1[0]);
                r2Real = Double.parseDouble(r2[0]);
            }

        } else {
            r = Double.parseDouble(res[0].split("=")[1].trim().split(" ")[0]);
            r1Real = r;
            r2Real = r;
        }


        return new Roots(r1Real, r1Imagine, r2Real, r2Imagine);
    }

    /**
     * Gets the possible result type given the values of a, b, and c
     * @param a
     * @param b
     * @param c
     * @return result type from inputs
     */
    public static ResultType getResultType(double a, double b, double c) {
        if (a == 0 ||
                Double.isNaN(a) ||
                Double.isNaN(b) ||
                Double.isNaN(c)

        ) {
            return null;
        }

        double discriminant = b * b - 4 * a * c;

        if (discriminant == 0) {
            return ResultType.ONE_ROOT;
        } else if (discriminant > 0) {
            return ResultType.TWO_ROOTS;
        } else {
            return ResultType.COMPLEX_ROOTS;
        }
    }

    /**
     * Ensures that the block combinations are valid
     * @param a
     * @param b
     * @param c
     * @param r
     * @return ture if the block combinations are valid
     */
    public static boolean isValidCombo(double a, double b, double c, ResultType r) {
        return getResultType(a, b, c) == r;
    }

}
