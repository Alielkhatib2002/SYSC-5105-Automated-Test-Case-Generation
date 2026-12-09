package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DataHelperTests.enums.InputType;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Time;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Validity;
import org.TestCaseGeneration.cases.DataHelperTests.records.TestCaseInfo;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.stream.Stream;

import static org.TestCaseGeneration.cases.DateHelper.getDateAndTime;
import static org.TestCaseGeneration.cases.DateHelper.prettifyDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests getDateAndTime
 * @author Ali El-Khatib
 */
public class DateAndTimeTest {

    /**
     * Ensures that the combination of blocks is valid.
     * @param type
     * @param validity
     * @param time
     * @return true if valid combo
     */
    private static boolean isValidCombo(InputType type, Validity validity, Time time){
        if (validity == Validity.INVALID) {
            return type == InputType.STRING && time == null;
        }
        return time != null;

    }

    private static int order = 3;

    /**
     *  Generates combinations that will be used by the test case generator to build test cases. This supports conbinatorial
     *  and category partition as 3 are the maximum order, and 2 is pairwise. The test combos are mostly making sure
     *  that the specific behaviour is being covered
     * @return combos
     */
    private static HashMap<TestCaseInfo, Boolean> generateCombos() {
        HashMap<TestCaseInfo, Boolean> combos = new HashMap<>();

        for (InputType type : InputType.values()) {
            for (Validity validity : Validity.values()) {
                if (validity == Validity.INVALID) {
                    if (isValidCombo(type, validity, null)) {
                        combos.put(new TestCaseInfo(type, validity, null, null), false);
                    }
                } else {
                    for (Time time : Time.values()) {
                        if (!isValidCombo(type, validity, time)) {
                            continue;
                        }
                        if (order == 2) {
                            combos.put(new TestCaseInfo(type, validity, null, null), false);
                            combos.put(new TestCaseInfo(type, null, null, time), false);
                            combos.put(new TestCaseInfo(null, validity, null, time), false);

                        } else if (order == 3) {
                            combos.put(new TestCaseInfo(type, validity, null, time), false);

                        }
                        //No order 4 since there are only 3 characteristics
                    }

                }


            }
        }
        return combos;
    }

    /**
     * Uses generated combos from generateCombos as an input into the utility function from DateHelperUtility
     *
     * @return a stream to be used by the parameterized test
     */
    private static Stream<Arguments> generateTestCaseInputs() {
        return DateHelperUtility.generateTestCaseInputs(generateCombos());
    }

    /**
     * Test getDateAndTime using the stream
     * @param timestamp
     * @param test
     */
    @ParameterizedTest
    @MethodSource("generateTestCaseInputs")
    void testGetDateAndTime(Object timestamp, TestCaseInfo test) {

        if (test.validity() == Validity.INVALID) {
            assertThrows(
                    IllegalArgumentException.class, () -> getDateAndTime((String) timestamp)
            );
        } else {
            String dateFormat = "dd/MM/yyyy, hh:mm a";
            String expected = new SimpleDateFormat(dateFormat).format(Long.parseLong(timestamp.toString()));
            if (test.type() == InputType.LONG) {
                assertEquals(expected, getDateAndTime((long) timestamp));
            } else {
                assertEquals(expected, getDateAndTime((String) timestamp));
            }
        }
    }
}
