package org.TestCaseGeneration.cases.QuadraticTests;
import org.TestCaseGeneration.cases.Quadratic;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class QuadraticMetamorphicTest {

    static double[] a = {1, 2, 3};
    static double[] b = {5, 7, 2};
    static double[] c = {-7, -10, 20};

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


    @ParameterizedTest
    @MethodSource("generateMetamorphicInputs")
    void testScale(double a, double b, double c) {
        assertDoesNotThrow(() -> Quadratic.solveQuadratic(a,b,c));
        assertDoesNotThrow(() -> Quadratic.solveQuadratic(2*a,2*b,2*c));
    }

    @ParameterizedTest
    @MethodSource("generateMetamorphicInputs")
    void testNegativeValues(double a, double b, double c) {
        assertDoesNotThrow(() -> Quadratic.solveQuadratic(a,b,c));
        assertDoesNotThrow(() -> Quadratic.solveQuadratic(-a,-b,-c));
    }

    @ParameterizedTest
    @MethodSource("generateMetamorphicInputs")
    void testNegateOnlyB(double a, double b, double c) {
        assertDoesNotThrow(() -> Quadratic.solveQuadratic(a,b,c));
        assertDoesNotThrow(() -> Quadratic.solveQuadratic(a,-b,c));
    }

    @ParameterizedTest
    @MethodSource("generateMetamorphicInputs")
    void testReciprocal(double a, double b, double c) {
        assertDoesNotThrow(() -> Quadratic.solveQuadratic(a,b,c));
        assertDoesNotThrow(() -> Quadratic.solveQuadratic(c,b,a));
    }

    @ParameterizedTest
    @MethodSource("generateComplexRoots")
    void testComplexRoot(double a, double b, double c) {
        assertDoesNotThrow(() -> Quadratic.solveQuadratic(a,b,c));
    }
}
