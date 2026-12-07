package org.TestCaseGeneration.cases.DataHelperTests.DateOnlyTests;

import org.TestCaseGeneration.cases.DateHelper.DateFormats;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.TestCaseGeneration.cases.DateHelper.getDateOnly;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests getDateOnlyString
 * @author Ali El-Khatib
 */
public class DateOnlyStringTest {


    /**
     * Blocks for the day
     */
    enum DayType {
        Leap,
        Normal,
        Invalid
    }

    /**
     * Generates a stream of inputs using the day and date format. this is locked at order 2 so it supports both
     * combinatorial and category partition
     * @return a stream of test cases
     */
    private static Stream<Arguments> generateTestCaseInputs(){
        List<Arguments> args = new ArrayList<>();

        long leapDay = LocalDate.of(2020, 2, 29).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();


        args.add(Arguments.of("29/02/2020", leapDay, null)); //Test for leap day specificly
        args.add(Arguments.of("abc123", 0, null)); //Random bad input



        //Test using all date formats
        for (DateFormats format: DateFormats.values()) {

            for (DayType day: DayType.values()) {
                LocalDate date = null;
                switch (day) {
                    case Normal -> date = LocalDate.of(2026, 5, 7);
                    case Leap -> date = LocalDate.of(2020, 2, 29);
                    case Invalid -> date = null;
                }
                if (date != null) {
                    long timestamp = date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                    String dateVal = new SimpleDateFormat(format.getDateFormat()).format(timestamp);
                    long expected = 0;
                    if (format.getDateFormat().startsWith("dd/MM/yyyy")) {
                        expected = timestamp;
                    }
                    args.add(Arguments.of(dateVal, expected, format));
                } else {
                    String value = format.getDateFormat().replace("dd", "32");
                    value = value.replace("MM", "14");
                    value = value.replace("yyyy", "2020");
                    args.add(Arguments.of(value, 0, format));
                }


            }
           

        }
        return args.stream();
    }

    /**
     * Uses the stream of inputs to test getDateOnly
     * @param date the date
     * @param expected expected val
     * @param format the date format
     */
    @ParameterizedTest
    @MethodSource("generateTestCaseInputs")
    void testGetDateOnly(String date, long expected, DateFormats format){
        assertEquals(expected, getDateOnly(date));
    }
}
