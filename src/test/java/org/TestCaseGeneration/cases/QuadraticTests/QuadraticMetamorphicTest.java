package org.TestCaseGeneration.cases.QuadraticTests;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.TestCaseGeneration.cases.Quadratic;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class QuadraticMetamorphicTest {

    static double[] a = {1, 2, 3};
    static double[] b = {5, 7, 2};
    static double[] c = {-7, -10, 20};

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

    /**
     * @author Hasan Al-Hasoo
     * Generates the test inputs for metamorphic testing.
     * @return input stream
     */
    public static Stream<Arguments> generateMetamorphicInputs() {

        List<Arguments> input = new ArrayList<>();

        for (double first: a){
            for (double second: b){
                for (double third: c){
                        input.add(Arguments.of(first, second, third));
                    }

                }
            }
        return input.stream();
    }

    /**
     * Testcase generator for complex roots
     * @return a stream of input values for testing complex roots with a negative discriminant
     */
    public static Stream<Arguments> generateComplexRoots() {

        List<Arguments> input = new ArrayList<>();

        for (double first: a){
            for (double second: b){
                for (double third: c){

                    double discriminant = second * second - (4*first*third);

                    if(discriminant < 0){
                        input.add(Arguments.of(first, second, third));
                    }

                }
            }
        }
        return input.stream();
    }

    /**
     * @author Hasan Al-Hasoo
     * Extracts roots from the output stream
     * @param a a value
     * @param b value
     * @param c value
     * @return root list
     */
    private Roots extractRoots (double a, double b, double c){

        outputStream.reset();

        Quadratic.solveQuadratic(a,b,c);

        Roots rootList = QuadraticTestHelper.extractOutputInfo(outputStream);

        assertNotNull(rootList, "No roots returned");

        return rootList;
    }

    /**
     * @author Hasan Al-Hasoo
     * Scaling test done by multiplying all values by x (2 in this case)
     * @param a value
     * @param b value
     * @param c value
     */
    @ParameterizedTest
    @MethodSource("generateMetamorphicInputs")
    void testScale(double a, double b, double c) {

        Roots originalList = extractRoots(a,b,c);

        Roots modifiedList = extractRoots(2*a,2*b,2*c);

        assertTrue(originalList.equalsWithTolerance(modifiedList));

        originalOut.println("--------------------------------------------------------------------------------------");
        originalOut.println("Scaling test");
        originalOut.println("Inputs are: " + a + ", " + b + ", " + c);
        originalOut.println("Original List: " + originalList);
        originalOut.println("Modified List: " + modifiedList);
        originalOut.println("--------------------------------------------------------------------------------------");
    }

    /**
     * @author Hasan Al-Hasoo
     * Test negation of all values relation
     * @param a value
     * @param b value
     * @param c value
     */
    @ParameterizedTest
    @MethodSource("generateMetamorphicInputs")
    void testNegativeValues(double a, double b, double c) {

        Roots originalList = extractRoots(a,b,c);

        Roots modifiedList = extractRoots(-a,-b,-c);

        assertTrue(originalList.equalsWithTolerance(modifiedList));

        originalOut.println("--------------------------------------------------------------------------------------");
        originalOut.println("Negate all values test");
        originalOut.println("Inputs are: " + a + ", " + b + ", " + c);
        originalOut.println("Original List: " + originalList);
        originalOut.println("Modified List: " + modifiedList);
        originalOut.println("--------------------------------------------------------------------------------------");
    }

    /**
     * @author Hasan Al-Hasoo
     * Negate only b value test
     * @param a value
     * @param b value
     * @param c value
     */
    @ParameterizedTest
    @MethodSource("generateMetamorphicInputs") //doesnt work yet
    void testNegateOnlyB(double a, double b, double c) {

        Roots originalList = extractRoots(a,b,c);

        Roots modifiedList = extractRoots(a,-b,c);

        Roots expected = QuadraticTestHelper.findRoots(a, -b, c);

        assertTrue(expected.equalsWithTolerance(modifiedList));

        originalOut.println("--------------------------------------------------------------------------------------");
        originalOut.println("Negate only b test");
        originalOut.println("Inputs are: " + a + ", " + b + ", " + c);
        originalOut.println("Original List: " + originalList);
        originalOut.println("Modified List: " + modifiedList);
        originalOut.println("--------------------------------------------------------------------------------------");
    }

    /**
     * @author Hasan Al-Hasoo
     * Reciprocal test
     * @param a value
     * @param b value
     * @param c value
     */
    @ParameterizedTest
    @MethodSource("generateMetamorphicInputs") //TBD
    void testReciprocal(double a, double b, double c) {

        if (b * b - 4 * a * c < 0 || a == 0 || c == 0){
            return;
        }

        Roots original = extractRoots(a, b, c);
        Roots reciprocal = extractRoots(c, b, a); //cy^2 + cy + a since y = 1/x

        double realnum1 = original.getRoot1Real(); //first root real component
        double imagnum1 = original.getRoot1Imaginary(); //first root imaginary component

        double firstDenominator = realnum1 * realnum1 + imagnum1 * imagnum1; //first root denominator

        double realnum2 = original.getRoot2Real(); //Second root real component
        double imagnum2 = original.getRoot2Imaginary(); //Second root imaginary component

        double secondDenominator = realnum2 * realnum2 + imagnum2 * imagnum2; //second root denominator

        double reciprocal1Real = realnum1 / firstDenominator;
        double reciprocal1Imag = -imagnum1 / firstDenominator; //negative because we multiply be the conjugate

        double reciprocal2Real = realnum2 / secondDenominator;
        double reciprocal2Imag = -imagnum2 / secondDenominator; //negative because we multiply be the conjugate

        //we need to compare the reciprocal using a roots object with respect to the one calculated using solveQuadratic()

        Roots expectedReciprocal = new Roots(reciprocal1Real, reciprocal1Imag, reciprocal2Real, reciprocal2Imag);

        assertTrue(expectedReciprocal.equalsWithTolerance(reciprocal));

        originalOut.println("--------------------------------------------------------------------------------------");
        originalOut.println("Reciprocal Test");
        originalOut.println("Inputs are: " + a + ", " + b + ", " + c);
        originalOut.println("Actual Object: " + reciprocal);
        originalOut.println("Expected Object: " + expectedReciprocal);
        originalOut.println("--------------------------------------------------------------------------------------");
    }

    /**
     * @author Hasan Al-Hasoo
     * Complex root test
     * @param a value
     * @param b value
     * @param c value
     */
    @ParameterizedTest
    @MethodSource("generateComplexRoots")
    void testComplexRoot(double a, double b, double c) {

        Roots originalList = extractRoots(a,b,c);

        double real1 = originalList.getRoot1Real();
        double imag1 = originalList.getRoot1Imaginary();
        double real2 = originalList.getRoot2Real();
        double imag2 = originalList.getRoot2Imaginary();

        assertEquals(imag1, -imag2, 0.001); //checks basic case when we have conjugate pairs
        assertEquals(real1, real2, 0.001);

        assertTrue(Math.abs(imag1) > 0.001); //case when roots are purely real
        assertTrue(Math.abs(imag2) > 0.001); //case when roots are purely real

        originalOut.println("--------------------------------------------------------------------------------------");
        originalOut.println("Complex root testing");
        originalOut.println("Inputs are: " + a + ", " + b + ", " + c);
        originalOut.println("Roots are: " + originalList);
        originalOut.println("--------------------------------------------------------------------------------------");


    }
}
