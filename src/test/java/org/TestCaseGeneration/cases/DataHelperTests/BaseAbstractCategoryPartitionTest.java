package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DataHelperTests.DateOnlyTests.DateOnlyLongTest;
import org.TestCaseGeneration.cases.DataHelperTests.DateOnlyTests.DateOnlyStringTest;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Date;
import org.TestCaseGeneration.cases.DataHelperTests.enums.DateValidity;
import org.TestCaseGeneration.cases.DataHelperTests.enums.InputType;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Validity;
import org.TestCaseGeneration.cases.DataHelperTests.records.TestCaseInfo;
import org.TestCaseGeneration.cases.DateHelper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.stream.Stream;

import static org.TestCaseGeneration.cases.DataHelperTests.TimeDifferenceTest.generateTimeDifferenceInputs;
import static org.TestCaseGeneration.cases.DateHelper.*;
import static org.TestCaseGeneration.cases.DateHelper.getDateAndTime;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.CALLS_REAL_METHODS;

public abstract class BaseAbstractCategoryPartitionTest {

    public enum TestType {
        COMBINATORIAL,
        CATEGORY
    }
    
    private static  TestType testType = null;

    

    public BaseAbstractCategoryPartitionTest(TestType testType) {
        this.testType = testType;
    }

    /**
     * Use the stream of inputs to test the dates
     * @param timestamp
     * @param test
     */
    @ParameterizedTest
    @MethodSource("prettifyStream")
    void testPrettifyDate(Object timestamp, TestCaseInfo test) {

        if (test.validity() == Validity.INVALID) {
            assertThrows(
                    NumberFormatException.class, () -> prettifyDate((String) timestamp)
            );
        } else {
            String dateFormat;
            if (test.date() == Date.TODAY) {
                dateFormat = "hh:mm a";
            } else {
                dateFormat = "dd MMM hh:mm a";
            }
            String expected = new SimpleDateFormat(dateFormat).format(Long.parseLong(timestamp.toString()));
            if (test.type() == InputType.LONG) {
                assertEquals(expected, prettifyDate((long) timestamp));
            } else {
                assertEquals(expected, prettifyDate((String) timestamp));
            }
        }
    }

    /**
     * Use the stream of inputs to test the dates
     * @param format
     * @param timestamp
     */
    @ParameterizedTest
    @MethodSource("desiredFormatStream")
    void testGetDesiredFormat(DateHelper.DateFormats format, long timestamp) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(format.getDateFormat(), Locale.getDefault());

        assertEquals(dateFormat.format(timestamp), getDesiredFormat(format, timestamp));
    }

    /**
     * Test getDateAndTime using the stream
     * @param timestamp
     * @param test
     */
    @ParameterizedTest
    @MethodSource("dateAndTimeStream")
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

    @ParameterizedTest
    @MethodSource("timeBetweenStream")
    void testGetHoursBetweenTwoDate(String old,String newD, DateHelper.DateFormats dateFormats) {
        SimpleDateFormat format = new SimpleDateFormat(dateFormats.getDateFormat());

        Long actualTime = DateHelper.getHoursBetweenTwoDate(old, newD, dateFormats);

        try {
            long expectedTime = (format.parse(old).getTime() - format.parse(newD).getTime()) / (3600000); //# of ms in an hour (1000 x 60 x 60)
            assertEquals(expectedTime, actualTime);
        } catch (ParseException e) {
            assertNull(actualTime);
        }
    }

    @ParameterizedTest
    @MethodSource("timeBetweenStream")
    void testGetMinutesBetweenTwoDate(String old,String newD, DateHelper.DateFormats dateFormats) {
        SimpleDateFormat format = new SimpleDateFormat(dateFormats.getDateFormat());

        Long actualTime = DateHelper.getMinutesBetweenTwoDates(old, newD, dateFormats);

        try {
            long expectedTime = (format.parse(old).getTime() - format.parse(newD).getTime()) / (60000); //# of ms in an hour (1000 x 60 x 60)
            assertEquals(expectedTime, actualTime);
        } catch (ParseException e) {
            assertNull(actualTime);
        }
    }

    @ParameterizedTest
    @MethodSource("timeBetweenStream")
    void testGetDaysBetweenTwoDate(String old,String newD, DateHelper.DateFormats dateFormats) {
        SimpleDateFormat format = new SimpleDateFormat(dateFormats.getDateFormat());

        Long actualTime = DateHelper.getDaysBetweenTwoDate(old, newD, dateFormats);

        try {
            long expectedTime = (format.parse(old).getTime() - format.parse(newD).getTime()) / (86400000); //# of ms in an hour (1000 x 60 x 60)
            assertEquals(expectedTime, actualTime);
        } catch (ParseException e) {
            assertNull(actualTime);
        }
    }

    /**
     * Uses the stream of inputs to test getDateOnly
     * @param date the date
     * @param expected expected val
     * @param format the date format
     */
    @ParameterizedTest
    @MethodSource("dateOnlyStringStream")
    void testGetDateOnly(String date, long expected, DateFormats format){
        assertEquals(expected, getDateOnly(date));
    }

    /**
     * Uses the stream of inputs to test getDateOnly
     * @param timestamp used as an input for the test
     * @param test used for logging
     */
    @ParameterizedTest
    @MethodSource("dateOnlyLongStream")
    void testGetDateOnlyLong(Object timestamp, TestCaseInfo test) {

        String dateFormat = "dd/MM/yyyy";
        String expected = new SimpleDateFormat(dateFormat).format(Long.parseLong(timestamp.toString()));
        assertEquals(expected, getDateOnly((long) timestamp));

    }

    /**
     * Uses the stream of inputs to test getTimeOnly
     * @param timeValMillis
     */
    @ParameterizedTest
    @MethodSource("timeOnlyStream")
    void testGetTime(long timeValMillis){

        String amOrPm;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timeValMillis);
        int hour = calendar.get(Calendar.HOUR);
        int min = calendar.get(Calendar.MINUTE);

        if (calendar.get(Calendar.AM_PM) == Calendar.PM){
            amOrPm = "PM";
        }
        else{
            amOrPm = "AM";
        }

        if(hour == 0){
            hour = 12;
        }

        String expected = String.format("%02d:%02d %s", hour, min, amOrPm); //%02 adds leading zero for formatting if needed

        String actualResult = DateHelper.getTimeOnly(timeValMillis);

        assertEquals(expected, actualResult);
    }

    /**
     * Uses tomorrow stream and test
     * @param today
     * @param tomorrow
     */
    @ParameterizedTest
    @MethodSource("tomorrowStream")
    void testGetTomorrow(String today, String tomorrow){
        MockedStatic<DateHelper> mock = Mockito.mockStatic(DateHelper.class, CALLS_REAL_METHODS);
        mock.when(DateHelper::getToday).thenReturn(today);
        String actual = DateHelper.getTomorrow();
        assertEquals(tomorrow, actual);
        mock.close();
    }

    @Test
    void testGetTodayWithTime(){
        String expected = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new java.util.Date());

        String actual = DateHelper.getTodayWithTime();

        assertEquals(expected, actual);
    }

    @Test
    void testGetToday(){

        String expected = new SimpleDateFormat("dd/MM/yyyy").format(new java.util.Date());

        String actualResult = DateHelper.getToday();

        assertEquals(expected, actualResult);
    }

    @ParameterizedTest
    @MethodSource("parseAnyDateStream")
    void testParseAnyDate(String date, boolean valid){

        long actualVal = DateHelper.parseAnyDate(date);

        if (!valid){
            assertEquals(0, actualVal);
        }
        else{
            assertNotEquals(0, actualVal);
        }
    }

    @ParameterizedTest
    @MethodSource("dateFromDaysStream")
    void testGetDateFromDays (int dayVal){
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, dayVal);

        String expectedVal = new SimpleDateFormat("dd-MMM-yy").format(calendar.getTime());

        String actualVal = DateHelper.getDateFromDays(dayVal);

        assertEquals(expectedVal, actualVal);
    }

    @ParameterizedTest
    @MethodSource("parseDateStream")
    void testParseDate(String date, DateValidity dateValidity, DateHelper.DateFormats dateFormats) throws ParseException {

        long actualVal = DateHelper.parseDate(date,dateFormats);

        if (dateValidity == DateValidity.VALID){
            SimpleDateFormat format = new SimpleDateFormat(dateFormats.getDateFormat());
            try{
                long expectedVal = format.parse(date).getTime();
                assertEquals(expectedVal, actualVal);
            }
            catch (ParseException e){
                fail("NOT PARSABLE");
            }
        }
        else{
            assertEquals(0, actualVal);
        }

    }

    /**
     * Tests all date formats for get desired format
     */
    @Test
    void testGetDesiredFormat() {
        for (DateFormats dateFormat: DateFormats.values()) {
            SimpleDateFormat f = new SimpleDateFormat(dateFormat.getDateFormat(), Locale.getDefault());
            assertEquals(getDesiredFormat(dateFormat), f.format(new java.util.Date()));
        }
    }


    // The rest of the functions just call getstreams from the helper classes. The order depends on if combinatorial or category is being selected
    public static Stream<Arguments> prettifyStream(){
        if (testType == TestType.CATEGORY) {
            return PrettyifyDateTest.generateTestCaseInputs(4);
        }
        return PrettyifyDateTest.generateTestCaseInputs(2);
    }

    public static Stream<Arguments> desiredFormatStream(){
        if (testType == TestType.CATEGORY) {
            return GetDesiredFormatTest.generateTestCaseInputs(4);
        }
        return GetDesiredFormatTest.generateTestCaseInputs(2);
    }

    public static Stream<Arguments> dateAndTimeStream(){
        if (testType == TestType.CATEGORY) {
            return DateAndTimeTest.generateTestCaseInputs(3);
        }
        return DateAndTimeTest.generateTestCaseInputs(2);
    }

    public static Stream<Arguments> timeBetweenStream() {
        if (testType == TestType.CATEGORY) {
            return generateTimeDifferenceInputs(5);
        }
        return generateTimeDifferenceInputs(2);
    }

    public static Stream<Arguments> dateOnlyStringStream() {
        return DateOnlyStringTest.generateTestCaseInputs();
    }

    public static Stream<Arguments> dateOnlyLongStream() {
        return DateOnlyLongTest.generateTestCaseInputs();
    }

    public static Stream<Arguments> parseAnyDateStream(){
        return ParseAnyDateTest.parseAnyDateCombinations();
    }

    public static Stream<Arguments> timeOnlyStream() {
        if (testType == TestType.CATEGORY) {
            return TimeOnlyTest.generateCharacteristicCombos(4);
        }
        return TimeOnlyTest.generateCharacteristicCombos(2);
        
    }

    public static Stream<Arguments> tomorrowStream() {
        return GetTomorrowTest.generateGetTomorrrowCombinations();
    }

    public static Stream<Arguments> dateFromDaysStream() {
        return GetDateFromDaysTest.dateInputGenerator();
    }

    public static Stream<Arguments> parseDateStream(){
        return ParseDateTest.parseDateGenerator();
    }






}
