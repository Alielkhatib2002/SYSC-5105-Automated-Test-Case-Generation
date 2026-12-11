package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DateHelper;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.stream.Stream;

import static org.TestCaseGeneration.cases.DateHelper.getDesiredFormat;
import static org.TestCaseGeneration.cases.DateHelper.parseDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DateHelperMetamorphicTest {

    static int[] days = {-30, -7, -1, 0, 1, 7, 30};

    /**
     * @author Hasan Al-Hasoo
     * Generator used to generate day values for testing reversed dates.
     * @return stream of testcase inputs containing day values.
     */
    static Stream<Arguments> generateValuesForDataReversalRelation(){
        List<Arguments> testCases = new ArrayList<>();

        for (int d: days){
            testCases.add(Arguments.of(d));
        }
        return testCases.stream();
    }

    @ParameterizedTest
    @MethodSource("generateValuesForDataReversalRelation")
    void testDateReversal(int days){
        Calendar calendar;
        calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(2002, Calendar.AUGUST, 21, 10, 30);

        DateHelper.DateFormats targetFormat = DateHelper.DateFormats.D_DDMMYYYYHHMMA;

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(targetFormat.getDateFormat());

        String originalDate = simpleDateFormat.format(calendar.getTime());

        calendar.add(Calendar.DAY_OF_MONTH, days);

        String modifiedDate = simpleDateFormat.format(calendar.getTime());

        Long newDateResult = DateHelper.getHoursBetweenTwoDate(modifiedDate, originalDate, targetFormat);
        Long originalDateResult = DateHelper.getHoursBetweenTwoDate(originalDate, modifiedDate, targetFormat);
        assertNotNull(originalDateResult);
        assertEquals(-originalDateResult, newDateResult);
    }

    /**
     * Check if getHoursBetweenTwoDate is equal to getDaysBetweenTwoDate for  the same date after converting hours to minutes
     * @param days
     */
    @ParameterizedTest
    @MethodSource("generateValuesForDataReversalRelation")
    void testTimeBetweenMinuteToHours(int days){
        Calendar calendar;
        calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(2002, Calendar.AUGUST, 21, 10, 30);

        DateHelper.DateFormats targetFormat = DateHelper.DateFormats.D_DDMMYYYYHHMMA;

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(targetFormat.getDateFormat());

        String originalDate = simpleDateFormat.format(calendar.getTime());

        calendar.add(Calendar.DAY_OF_MONTH, days);

        String modifiedDate = simpleDateFormat.format(calendar.getTime());

        Long hourDiff = DateHelper.getHoursBetweenTwoDate(modifiedDate, originalDate, targetFormat);
        Long minDiff = DateHelper.getMinutesBetweenTwoDates(modifiedDate, originalDate, targetFormat);

        assertNotNull(hourDiff);
        assertEquals(hourDiff * 60, minDiff);
    }

    /**
     * Check if getHoursBetweenTwoDate is equal to getDaysBetweenTwoDate for  the same date after converting days to hours
     * @param days
     */
    @ParameterizedTest
    @MethodSource("generateValuesForDataReversalRelation")
    void testTimeBetweenDaysToHours(int days){
        Calendar calendar;
        calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(2002, Calendar.AUGUST, 21, 10, 30);

        DateHelper.DateFormats targetFormat = DateHelper.DateFormats.D_DDMMYYYYHHMMA;

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(targetFormat.getDateFormat());

        String originalDate = simpleDateFormat.format(calendar.getTime());

        calendar.add(Calendar.DAY_OF_MONTH, days);

        String modifiedDate = simpleDateFormat.format(calendar.getTime());

        Long hourDiff = DateHelper.getHoursBetweenTwoDate(modifiedDate, originalDate, targetFormat);
        Long dayDiff = DateHelper.getDaysBetweenTwoDate(modifiedDate, originalDate, targetFormat);

        assertNotNull(dayDiff);
        assertEquals(hourDiff, dayDiff  * 24);
    }

    /**
     * Check if getMinutesBetweenTwoDates is equal to getDaysBetweenTwoDate for  the same date after converting days to minutes
     * @param days
     */
    @ParameterizedTest
    @MethodSource("generateValuesForDataReversalRelation")
    void testTimeBetweenDaysToMinutess(int days){
        Calendar calendar;
        calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(2002, Calendar.AUGUST, 21, 10, 30);

        DateHelper.DateFormats targetFormat = DateHelper.DateFormats.D_DDMMYYYYHHMMA;

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(targetFormat.getDateFormat());

        String originalDate = simpleDateFormat.format(calendar.getTime());

        calendar.add(Calendar.DAY_OF_MONTH, days);

        String modifiedDate = simpleDateFormat.format(calendar.getTime());

        Long minDiff = DateHelper.getMinutesBetweenTwoDates(modifiedDate, originalDate, targetFormat);
        Long dayDiff = DateHelper.getDaysBetweenTwoDate(modifiedDate, originalDate, targetFormat);


        assertNotNull(dayDiff);
        assertEquals(minDiff, dayDiff  * 24 * 60);
    }

    private static Stream<Arguments> generateParseAfterDesiredFormatArgs(){
        long timestamp = 1796601808; //Got this from timestamp generator online called bairesdev

        List<Arguments> args = new ArrayList<>();
        for (DateHelper.DateFormats format: DateHelper.DateFormats.values()) {
            args.add(Arguments.of(format, timestamp));

        }
        return args.stream();
    }

    @ParameterizedTest
    @MethodSource("generateParseAfterDesiredFormatArgs")
    void testParseAfterGetDesiredFormat(DateHelper.DateFormats format, long timestamp){
        String date = getDesiredFormat(format, timestamp);
        long timestampFromFormat = parseDate(date, format);
        String newDate = getDesiredFormat(format, timestampFromFormat);
        assertEquals(newDate, date);
    }





}
