package org.TestCaseGeneration.cases;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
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
     * Generates the test inputs for metamorphic testing.
     * @return input stream
     */

    public static Stream<Arguments> generateMetamorphicInputs() {

        Stream<Arguments> input = Stream.of(Arguments.of(a[0], b[0], c[0]), Arguments.of(a[1], b[1], c[1]),
                Arguments.of(a[2], b[2], c[2]));
        return input;
    }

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

    private boolean compareOriginalAndModifiedRootLists(Double[] originalList, Double[] modifiedList){

        boolean isSameOrder = isExactRoot(originalList[0],originalList[1], modifiedList[0], modifiedList[1])
                && isExactRoot(originalList[2],originalList[3], modifiedList[2], modifiedList[3]);

        boolean isReverseOrder = isExactRoot(originalList[0],originalList[1], modifiedList[2], modifiedList[3])
                && isExactRoot(originalList[2],originalList[3], modifiedList[0], modifiedList[1]);

        return isReverseOrder || isSameOrder;
    }

    /**
     * @return true if the difference betwen real values and imaginary values falls or equal to 0.000001.
     * False otherwise
     */
    private boolean isExactRoot(double realVal1, double imagVal1, double realVal2, double imagVal2){

        return (Math.abs(realVal1 - realVal2) <= 0.000001) &&  ((Math.abs(imagVal1 - imagVal2) <= 0.000001));
    }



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

    @ParameterizedTest
    @MethodSource("generateMetamorphicInputs") //TBD
    void testReciprocal(double a, double b, double c) {
    }

    @ParameterizedTest
    @MethodSource("generateComplexRoots") //TBD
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
