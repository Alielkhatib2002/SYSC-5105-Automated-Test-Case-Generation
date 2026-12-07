//<AI DECLARATION: AI was used to help with reviewing important combinatorial blocks to ensure that nothing was missed?

package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DataHelperTests.enums.*;
import org.TestCaseGeneration.cases.DateHelper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Stream;

public class DataHelperCombinatorialTest {

    public static int order = 2;

    static Stream<Arguments> generateHoursBetweenTestInputs(){

        HashMap<HoursTestCaseInfo, Boolean> combinations = new HashMap<>();

        for (TimeDifference status: TimeDifference.values()) {
            for (DateHelper.DateFormats dateFormats : DateHelper.DateFormats.values()) {
                for (HourValidity hourOne : HourValidity.values()) {
                    for (HourValidity hourTwo : HourValidity.values()) {
                        for (DayDifference dayDifference : DayDifference.values()) {
                            if (order == 2) {
                                combinations.put(new HoursTestCaseInfo(null, null, null, hourTwo, dayDifference), false);
                                combinations.put(new HoursTestCaseInfo(status, null, null, null, dayDifference), false);
                                combinations.put(new HoursTestCaseInfo(status, dateFormats, null, null, null), false);
                                combinations.put(new HoursTestCaseInfo(null, null, hourOne, hourTwo, null), false);
                                combinations.put(new HoursTestCaseInfo(status, null, hourOne, null, null), false);
                                combinations.put(new HoursTestCaseInfo(status, null, null, hourTwo, null), false);
                                combinations.put(new HoursTestCaseInfo(null, dateFormats, null, hourTwo, null), false);
                                combinations.put(new HoursTestCaseInfo(null, dateFormats, null, null, dayDifference), false);
                                combinations.put(new HoursTestCaseInfo(null, dateFormats, hourOne, null, null), false);
                                combinations.put(new HoursTestCaseInfo(null, null, hourOne, null, dayDifference), false);
                            } else if (order == 3) {
                                combinations.put(new HoursTestCaseInfo(status, dateFormats, hourOne, null, null), false);
                                combinations.put(new HoursTestCaseInfo(status, dateFormats, null, null, dayDifference), false);
                                combinations.put(new HoursTestCaseInfo(status, null, hourOne, null, dayDifference), false);
                                combinations.put(new HoursTestCaseInfo(status, null, hourOne, hourTwo, null), false);
                                combinations.put(new HoursTestCaseInfo(null, dateFormats, hourOne, hourTwo, null), false);
                                combinations.put(new HoursTestCaseInfo(status, dateFormats, null, hourTwo, null), false);
                                combinations.put(new HoursTestCaseInfo(status, null, null, hourTwo, dayDifference), false);
                                combinations.put(new HoursTestCaseInfo(null, null, hourOne, hourTwo, dayDifference), false);
                                combinations.put(new HoursTestCaseInfo(null, dateFormats, null, hourTwo, dayDifference), false);
                                combinations.put(new HoursTestCaseInfo(null,dateFormats, hourOne, null, dayDifference), false);
                            } else if (order == 4) {
                                combinations.put(new HoursTestCaseInfo(null, dateFormats, hourOne, hourTwo, dayDifference), false);
                                combinations.put(new HoursTestCaseInfo(status, null, hourOne, hourTwo, dayDifference), false);
                                combinations.put(new HoursTestCaseInfo(status,dateFormats, null, hourTwo, dayDifference), false);
                                combinations.put(new HoursTestCaseInfo(status, dateFormats, hourOne, null, dayDifference), false);
                                combinations.put(new HoursTestCaseInfo(status, dateFormats, hourOne, hourTwo, null), false);
                            } else if (order == 5) {
                                combinations.put(new HoursTestCaseInfo(status, dateFormats, hourOne, hourTwo, dayDifference), false);
                            }
                        }
                    }
                }
            }
        }

        return DateHelperUtility.generateHoursTestCaseInputs(combinations);
    }

    static Stream<Arguments> parseAnyDateCombinations(){
        List<Arguments> testCases = new ArrayList<>();

        for (DateHelper.DateFormats dateFormats: DateHelper.DateFormats.values()){

            SimpleDateFormat format = new SimpleDateFormat(dateFormats.getDateFormat(), Locale.getDefault());

            Calendar calendar = Calendar.getInstance();
            calendar.clear();
            calendar.set(2002, Calendar.AUGUST, 21);

            String valid = format.format(calendar.getTime());

            testCases.add(Arguments.of(valid, true)); //valid case
        }
        testCases.add(Arguments.of("bad date", false)); //three invalid cases
        testCases.add(Arguments.of("1092-18/153", false));
        testCases.add(Arguments.of("F4KE", false));

        return testCases.stream();
    }

    static Stream<Arguments> generateGetTomorrrowCombinations(){

        List<Arguments> testCases = new ArrayList<>();

        for (DateBlock dateBlock: DateBlock.values()){
            for(LeapYearStatus leapYearStatus: LeapYearStatus.values()){

                int year;

                if (leapYearStatus == LeapYearStatus.LEAP_YEAR) {
                    year = 2028;
                }
                else{
                    year = 2023;
                }

                String today = "";
                String tomorrow = "";

                switch (dateBlock){

                    case LEAP_DAY -> {
                        today = "28/02/" + year;

                        if (leapYearStatus == LeapYearStatus.LEAP_YEAR){
                            tomorrow = "29/02/" + year;
                        }
                        else{
                            tomorrow = "01/03/" + year;
                        }
                    }

                    case NORMAL_DAY -> {
                        today = "21/08/" + year;
                        tomorrow = "22/08/" + year;
                    }

                    case END_MONTH -> {
                        today = "31/08/" + year;
                        tomorrow = "01/09/" + year;
                    }

                    case END_YEAR -> {
                        today = "31/12/" + year;
                        tomorrow = "01/01/" + (year + 1);
                    }
                }
                testCases.add(Arguments.of(today, tomorrow));
            }

        }

        return testCases.stream();
    }

    public static HashMap<GetTimeTestCaseInfo, Boolean> generateTimeCombinations() {

        HashMap<GetTimeTestCaseInfo, Boolean> combinations = new HashMap<>();

        for (Hour hour: Hour.values()){
            for (Minute minute: Minute.values()){
                for(SecondsBlock secondsBlock: SecondsBlock.values()){
                    for (DateBlock dateBlock: DateBlock.values()){
                        if (order == 2){
                            combinations.put(new GetTimeTestCaseInfo(null, null, minute, secondsBlock), false);
                            combinations.put(new GetTimeTestCaseInfo(dateBlock, null, minute, null), false);
                            combinations.put(new GetTimeTestCaseInfo(null, hour, minute, null), false);
                            combinations.put(new GetTimeTestCaseInfo(dateBlock, null, null, secondsBlock), false);
                            combinations.put(new GetTimeTestCaseInfo(dateBlock, hour, null, null), false);
                            combinations.put(new GetTimeTestCaseInfo(null, hour, null, secondsBlock), false);
                        } else if (order == 3) {
                            combinations.put(new GetTimeTestCaseInfo(dateBlock, hour, null, secondsBlock), false);
                            combinations.put(new GetTimeTestCaseInfo(null, hour, minute, secondsBlock), false);
                            combinations.put(new GetTimeTestCaseInfo(dateBlock, null, minute, secondsBlock), false);
                            combinations.put(new GetTimeTestCaseInfo(dateBlock, hour, minute, null), false);
                        } else if (order ==4) {
                            combinations.put(new GetTimeTestCaseInfo(dateBlock, hour, minute, secondsBlock), false);
                        }
                    }
                }
            }
        }

        return combinations;
    }

    static Stream<Arguments> dateInputGenerator (){
        List<Arguments> testCases = new ArrayList<>();

        int [] blocks = {-366, -30, -8, -1, 0, 1, 8, 30, 366};

        for (int dayVal: blocks){
            testCases.add(Arguments.of(dayVal));
        }

        return testCases.stream();
    }

    static Stream<Arguments> parseDataGenerator(){
        List<Arguments> testCases = new ArrayList<>();

        for (DateValidity dateValidity: DateValidity.values()){
            for (DateHelper.DateFormats dateFormats: DateHelper.DateFormats.values()){
                String date;
                Calendar calendar = Calendar.getInstance();
                calendar.clear();
                calendar.set(2002, Calendar.AUGUST, 21, 2, 30);

                SimpleDateFormat format = new SimpleDateFormat(dateFormats.getDateFormat());


                if (dateValidity == DateValidity.VALID){
                    date = format.format(calendar.getTime());
                }
                else{
                    date = "UNPARSABLE";
                }

                testCases.add(Arguments.of(date, dateValidity,  dateFormats));
            }
        }
        return testCases.stream();
    }


    @ParameterizedTest
    @MethodSource("org.TestCaseGeneration.cases.DataHelperTests.DateHelperUtility#generateCharacteristicCombos")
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
    @MethodSource("generateGetTomorrrowCombinations")
    void testGetTomorrow(String today, String tomorrow){
        MockedStatic<DateHelper> mock = Mockito.mockStatic(DateHelper.class, CALLS_REAL_METHODS);
            mock.when(DateHelper::getToday).thenReturn(today);
            String actual = DateHelper.getTomorrow();
            assertEquals(tomorrow, actual);
            mock.close();
    }

    @ParameterizedTest
    @MethodSource("parseAnyDateCombinations")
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
    @MethodSource("generateHoursBetweenTestInputs")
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
    @MethodSource("dateInputGenerator")
    void testGetDateFromDays (int dayVal){
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, dayVal);

        String expectedVal = new SimpleDateFormat("dd-MMM-yy").format(calendar.getTime());

        String actualVal = DateHelper.getDateFromDays(dayVal);

        assertEquals(expectedVal, actualVal);
    }
}
