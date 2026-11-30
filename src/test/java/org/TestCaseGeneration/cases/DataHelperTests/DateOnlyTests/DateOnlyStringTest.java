package org.TestCaseGeneration.cases.DataHelperTests.DateOnlyTests;

import org.TestCaseGeneration.cases.DateHelper.DateFormats;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Stream;

import static org.TestCaseGeneration.cases.DateHelper.getDateOnly;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class DateOnlyStringTest {

    public static int order = 2;

    private static boolean isValidCombo(DateFormats format, Integer day, Integer month, Integer year) {
        if (format != DateFormats.S_DDMMYYYY) {
            return day == null && month == null && year == null;
        }
        return day != null && month != null && year != null;
    }

    private static HashMap<DateOnlyTestCaseInfo, Boolean> generateCombos() {

        HashMap<DateOnlyTestCaseInfo, Boolean> combos = new HashMap<DateOnlyTestCaseInfo, Boolean>();
        int[] days = {-1, 0, 29, 30, 31, 32};
        int[] months = {-1, 0, 12, 13};
        int[] years = {2020, 2021};

        for (DateFormats format : DateFormats.values()) {
            if (format != DateFormats.S_DDMMYYYY) {
                combos.put(new DateOnlyTestCaseInfo(format, null, null, null), false);
            } else {
                for (int day: days) {
                    for (int month: months) {
                        for (int year: years) {
                            if (!isValidCombo(format, day, month, year)) {
                                continue;
                            }
                            if (order == 2) {
                                combos.put(new DateOnlyTestCaseInfo(format, day, null, null), false);
                                combos.put(new DateOnlyTestCaseInfo(format, null, month, null), false);
                                combos.put(new DateOnlyTestCaseInfo(format, null, null, year), false);
                                combos.put(new DateOnlyTestCaseInfo(null, day, month, null), false);
                                combos.put(new DateOnlyTestCaseInfo(null, day, null, year), false);
                                combos.put(new DateOnlyTestCaseInfo(null, null, month, year), false);
                            } else if (order == 3) {
                                combos.put(new DateOnlyTestCaseInfo(format, day, month, null), false);
                                combos.put(new DateOnlyTestCaseInfo(format, day, null, year), false);
                                combos.put(new DateOnlyTestCaseInfo(format, null, month, year), false);
                                combos.put(new DateOnlyTestCaseInfo(null, day, month, year), false);
                            } else if (order == 4) {
                                combos.put(new DateOnlyTestCaseInfo(format, day, month, year), false);
                            }
                        }
                    }
                }
            }
        }
        return combos;
    }

//    private static Stream<Arguments> generateTestCaseInputs(){
//        List<Arguments> args = new ArrayList<>();
//
//        long leapDay = LocalDate.of(2020, 2, 29).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
//
//        args.add(Arguments.of("29/02/2020", leapDay)); //Test for leap day specificly
//        args.add(Arguments.of("abc123", 0)); //Random bad input
//
//
//
//        //Test using all date formats
//        for (DateFormats format: DateFormats.values()) {
//
//            String dateVal = new SimpleDateFormat(format.getDateFormat()).format(timestamp);
//            long expected = 0;
//            if (format == DateFormats.S_DDMMYYYY) {
//                expected = timestamp;
//            }
//            args.add(Arguments.of(dateVal, timestamp));
//
//        }
//        return args.stream();
//    }

    private static Stream<Arguments> generateTestCaseInputs(){
        HashMap<DateOnlyTestCaseInfo, Boolean> combos = generateCombos();
        List<Arguments> args = new ArrayList<>();
        args.add(Arguments.of("abc123", 0)); // Add 1 string case


        for (DateOnlyTestCaseInfo info: combos.keySet()) {
            args.add(Arguments.of())
        }


    }

    @ParameterizedTest
    @MethodSource("generateTestCaseInputs")
    void testGetDateOnly(String date, long expected){
        assertEquals(expected, getDateOnly(date));
    }
}
