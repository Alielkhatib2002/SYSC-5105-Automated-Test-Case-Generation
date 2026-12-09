package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DataHelperTests.enums.InputType;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Validity;
import org.TestCaseGeneration.cases.DataHelperTests.records.TestCaseInfo;
import org.TestCaseGeneration.cases.DateHelper.DateFormats;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

import static org.TestCaseGeneration.cases.DateHelper.getDesiredFormat;
import static org.TestCaseGeneration.cases.DateHelper.prettifyDate;
import static org.junit.jupiter.api.Assertions.*;

public class GetDesiredFormatTest {

    @Test
    void testGetDesiredFormat(){
        for (DateFormats loopFormat: DateFormats.values()) {
            SimpleDateFormat f = new SimpleDateFormat(loopFormat.getDateFormat(), Locale.getDefault());
            assertEquals(getDesiredFormat(loopFormat), f.format(new Date()));
        }

    }


    public static Stream<Arguments> generateTestCaseInputs(){
        List<Arguments> tests = new ArrayList<>();

        //TODO PrettifyDataTest.generateTestCaseInputs should probably be in some utility class since I reuse it herre
        List<Arguments> inputs = PrettyifyDateTest.generateTestCaseInputs().toList();

        for (Arguments args: inputs) {
            long timestap;
            TestCaseInfo info = (TestCaseInfo) args.get()[1];

            //We dont need use some of these we just continue. This method has less characteristics
            if (info.type() != InputType.LONG || info.validity() != Validity.VALID) {
                continue;
            }

            timestap = (long) args.get()[0];

            //Add timestamp to each format so we can test with different characteristics
            for (DateFormats format: DateFormats.values()) {
                tests.add(Arguments.of(format, timestap));
            }

        }

        return tests.stream();
    }
    /**
     * Use the stream of inputs to test the dates
     * @param format
     * @param timestamp
     */
    @ParameterizedTest
    @MethodSource("generateTestCaseInputs")
    void testPrettifyDate(DateFormats format, long timestamp) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(format.getDateFormat(), Locale.getDefault());

        assertEquals(dateFormat.format(timestamp), getDesiredFormat(format, timestamp));
    }


}
