package org.TestCaseGeneration.cases.DataHelperTests.DateOnlyTests;

import org.TestCaseGeneration.cases.DataHelperTests.DateHelperUtility;
import org.TestCaseGeneration.cases.DataHelperTests.TestCaseInfo;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Date;
import org.TestCaseGeneration.cases.DataHelperTests.enums.InputType;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Time;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Validity;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.stream.Stream;

import static org.TestCaseGeneration.cases.DateHelper.getDateOnly;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author Ali El-Khatib
 */
public class DateOnlyLongTest {

    private static HashMap<TestCaseInfo, Boolean> generateCombosForLongDateOnly() {
        HashMap<TestCaseInfo, Boolean> combos = new HashMap<>();

        // Only two characteristigs, so this covers pairwise and category partition
        for (Date date: Date.values()) {
            for (Time time: Time.values()) {
                    combos.put(new TestCaseInfo(InputType.LONG, Validity.VALID, date, time), false);
                }
            }


        return combos;
    }

    private static Stream<Arguments> generateTestCaseInputs() {
        return DateHelperUtility.generateTestCaseInputs(generateCombosForLongDateOnly());
    }

    @ParameterizedTest
    @MethodSource("generateTestCaseInputs")
    void testGetDateOnly(Object timestamp, TestCaseInfo test) {

        String dateFormat = "dd/MM/yyyy";
        String expected = new SimpleDateFormat(dateFormat).format(Long.parseLong(timestamp.toString()));
        assertEquals(expected, getDateOnly((long) timestamp));

    }
}
