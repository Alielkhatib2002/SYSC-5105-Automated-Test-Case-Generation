package org.TestCaseGeneration.cases;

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


// import static java.lang.IO.print;
import static org.TestCaseGeneration.cases.Quadratic.solveQuadratic;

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


    static double[] a = {-1, 1}; // Blocks: Negative, Positive, Zero [Error]
    static double[] b = {-5, 0, 8}; // Blocks: Negative, Positive, Zero [Error]
    static double[] c = {-9, 0, 5}; // Blocks: Negative, Positive, Zero [Error]

    /**
     * This function should find the pairs, and generate some stream that covers pairwise testing to be used as a
     * method source
     * @return pairwise input stream
     */
    public static Stream<Arguments> generatePairwiseInputs() {
        Map<List<Double>, Integer> pairCoverageMap = generatePairs();

        Set<List<Double>> keySet = pairCoverageMap.keySet();
        Set<List<Double>> testCaseInputs = new HashSet<>();

        int aIndex = 0;
        int bIndex = 0;
        int cIndex = 0;


        for (List<Double> pair: keySet) {
            if (pairCoverageMap.get(pair) == 1) {
                continue;
            }

            List<Double> testCase = new ArrayList<>(pair);

            // Fill null case
            if (testCase.get(0) == null) {
                testCase.set(0, a[aIndex % a.length]);
                aIndex++;
            } else if (testCase.get(1) == null) {
                testCase.set(1, b[bIndex % b.length]);
                bIndex++;
            } else if (testCase.get(2) == null) {
                testCase.set(2, c[cIndex % c.length]);
                cIndex++;
            }

            testCaseInputs.add(testCase);

            Double aValue = testCase.get(0);
            Double bValue = testCase.get(1);
            Double cValue = testCase.get(2);

            pairCoverageMap.put(Arrays.asList(aValue, bValue, null), 1);
            pairCoverageMap.put(Arrays.asList(aValue, null, cValue), 1);
            pairCoverageMap.put(Arrays.asList(null, bValue, cValue), 1);


        }

        return testCaseInputs.stream().map(testCase -> Arguments.of(testCase.toArray()));


    }

    /**
     * Generate a set of pairs from the specified characteristics
     * @return set of pairs
     */
    private static  HashMap<List<Double>, Integer> generatePairs() {

        HashMap<List<Double>, Integer> pairs = new HashMap<>();

        for (double first: a){
            for (double second: b){
                pairs.put(Arrays.asList(first,second, null), 0);
            }
        }

        for (double first: a){
            for (double second: c){
                pairs.put(Arrays.asList(first, null ,second), 0);
            }
        }

        for (double first: b){
            for (double second: c){
                pairs.put(Arrays.asList(null, first,second), 0);
            }
        }

        return pairs;
    }

    @ParameterizedTest
    @MethodSource("generatePairwiseInputs")
    void testSolveQuadratic(double a, double b, double c) {
        solveQuadratic(a, b, c);
        Double[] res = extractOutputInfo();
        double res1= res[0];

    }

    public static Double[] extractOutputInfo() {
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


                    String r1Num = r1[2].replace("i", "");
                    if (r1Num.isEmpty() || r1Num.equals("+")) {
                        r1Imagine = 1;
                    } else if (r1Num.equals("-")) {
                        r1Imagine = -1;
                    } else {
                        r1Imagine = Double.parseDouble(r1Num);
                    }

                    String r2Num = r2[2].replace("i", "");
                    if (r2Num.isEmpty() || r2Num.equals("+")) {
                        r2Imagine = 1;
                    } else if (r2Num.equals("-")) {
                        r2Imagine = -1;
                    } else {
                        r2Imagine = Double.parseDouble(r2Num);
                    }

                    int x1ImagineSign = r1[1].equals("-")    ? -1: 1;
                    int x2ImagineSign = r2[1].equals("-") ? -1: 1;

                    r1Imagine *= x1ImagineSign;
                    r2Imagine *= x2ImagineSign;

                } else {
                    String r1Num = r1[0].replace("i", "");
                    if (r1Num.isEmpty() || r1Num.equals("+")) {
                        r1Imagine = 1;
                    } else if (r1Num.equals("-")) {
                        r1Imagine = -1;
                    } else {
                        r1Imagine = Double.parseDouble(r1Num);
                    }

                    String r2Num = r2[0].replace("i", "");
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


        return new Double[]{r1Real, r1Imagine, r2Real, r2Imagine};
    }
}