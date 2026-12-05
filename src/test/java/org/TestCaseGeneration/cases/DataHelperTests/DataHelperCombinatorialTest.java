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

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.Mockito.*;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DataHelperCombinatorialTest {

    public static int order = 2;

    public static HashMap<TimeTestCaseInfo, Boolean> generateTimeCombinations() {

        HashMap<TimeTestCaseInfo, Boolean> combinations = new HashMap<>();

        for (Hour hour: Hour.values()){
            for (Minute minute: Minute.values()){
                for(SecondsBlock secondsBlock: SecondsBlock.values()){
                    for (DateBlock dateBlock: DateBlock.values()){
                        if (order == 2){
                            combinations.put(new TimeTestCaseInfo(null, null, minute, secondsBlock), false);
                            combinations.put(new TimeTestCaseInfo(dateBlock, null, minute, null), false);
                            combinations.put(new TimeTestCaseInfo(null, hour, minute, null), false);
                            combinations.put(new TimeTestCaseInfo(dateBlock, null, null, secondsBlock), false);
                            combinations.put(new TimeTestCaseInfo(dateBlock, hour, null, null), false);
                            combinations.put(new TimeTestCaseInfo(null, hour, null, secondsBlock), false);
                        } else if (order == 3) {
                            combinations.put(new TimeTestCaseInfo(dateBlock, hour, null, secondsBlock), false);
                            combinations.put(new TimeTestCaseInfo(null, hour, minute, secondsBlock), false);
                            combinations.put(new TimeTestCaseInfo(dateBlock, null, minute, secondsBlock), false);
                            combinations.put(new TimeTestCaseInfo(dateBlock, hour, minute, null), false);
                        } else if (order ==4) {
                            combinations.put(new TimeTestCaseInfo(dateBlock, hour, minute, secondsBlock), false);
                        }
                    }
                }
            }
        }

        return combinations;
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

    static Stream<Arguments> generateHoursBetweenTestInputs(){
        HashMap<HoursTestCaseInfo, Boolean> combos = new HashMap<>();
        List<Arguments> testCases = new ArrayList<>();

        for (DateHelper.DateFormats formats: DateHelper.DateFormats.values()){
            for (TimeDifference timeDifference : TimeDifference.values()){
                for (HourValidity validityOne: HourValidity.values()){
                    for (HourValidity validityTwo: HourValidity.values()){ //this could be made better yes,

                        if (order == 2){
                            combos.put(new HoursTestCaseInfo(timeDifference, formats, null, null), false);
                            combos.put(new HoursTestCaseInfo(null, null, validityOne, validityTwo), false);
                            combos.put(new HoursTestCaseInfo(timeDifference, null, null, validityTwo), false);
                            combos.put(new HoursTestCaseInfo(null, formats, null, validityTwo), false);
                            combos.put(new HoursTestCaseInfo(null, formats, validityOne, null), false);
                            combos.put(new HoursTestCaseInfo(timeDifference, null, validityOne, null), false);
                        }

                        if (order == 3){
                            combos.put(new HoursTestCaseInfo(timeDifference, formats, validityOne, null), false);
                            combos.put(new HoursTestCaseInfo(null, formats, validityOne, validityTwo), false);
                            combos.put(new HoursTestCaseInfo(timeDifference, null, validityOne, validityTwo), false);
                            combos.put(new HoursTestCaseInfo(timeDifference, formats, null, validityTwo), false);
                        }
                        if (order == 4){
                            combos.put(new HoursTestCaseInfo(timeDifference, formats, validityOne, validityTwo), false);
                        }
                    }
                }
            }
        }
        return DateHelperUtility.generateHoursTestCaseInputs(combos);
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

}
