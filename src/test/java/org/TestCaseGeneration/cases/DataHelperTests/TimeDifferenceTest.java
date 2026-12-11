package org.TestCaseGeneration.cases.DataHelperTests.TimeDifferenceTests;

import org.TestCaseGeneration.cases.DataHelperTests.enums.DayDifference;
import org.TestCaseGeneration.cases.DataHelperTests.enums.HourValidity;
import org.TestCaseGeneration.cases.DataHelperTests.enums.TimeDifference;
import org.TestCaseGeneration.cases.DataHelperTests.records.TimeDifferenceTestCaseInfo;
import org.TestCaseGeneration.cases.DateHelper;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class TimeDifferenceTest {

    static Stream<Arguments> generateHoursBetweenTestInputs() {
        return generateTimeDifferenceInputs(5);
    }

    static Stream<Arguments> generateMinutesBetweenTestInputs() {
        return generateTimeDifferenceInputs(5);
    }

    static Stream<Arguments> generateDaysBetweenTestInputs() {
        return generateTimeDifferenceInputs(5);
    }

    /**
     * @author Hasan Al-Hasoo
     * Generator method for that is used to generate inputs passed to the method
     * generateHoursTestCaseInputs. This method handles 5 orders since there are 5 characteristics.
     * This method is used to feed combination and category partition tests
     * @return stream of test inputs
     */
    public static Stream<Arguments> generateTimeDifferenceInputs(int order){

        HashMap<TimeDifferenceTestCaseInfo, Boolean> combinations = new HashMap<>();

        for (TimeDifference status: TimeDifference.values()) {
            for (DateHelper.DateFormats dateFormats : DateHelper.DateFormats.values()) {
                for (HourValidity hourOne : HourValidity.values()) {
                    for (HourValidity hourTwo : HourValidity.values()) {
                        for (DayDifference dayDifference : DayDifference.values()) {
                            if (order == 2) {
                                combinations.put(new TimeDifferenceTestCaseInfo(null, null, null, hourTwo, dayDifference), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(status, null, null, null, dayDifference), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(status, dateFormats, null, null, null), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(null, null, hourOne, hourTwo, null), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(status, null, hourOne, null, null), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(status, null, null, hourTwo, null), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(null, dateFormats, null, hourTwo, null), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(null, dateFormats, null, null, dayDifference), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(null, dateFormats, hourOne, null, null), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(null, null, hourOne, null, dayDifference), false);
                            } else if (order == 3) {
                                combinations.put(new TimeDifferenceTestCaseInfo(status, dateFormats, hourOne, null, null), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(status, dateFormats, null, null, dayDifference), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(status, null, hourOne, null, dayDifference), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(status, null, hourOne, hourTwo, null), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(null, dateFormats, hourOne, hourTwo, null), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(status, dateFormats, null, hourTwo, null), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(status, null, null, hourTwo, dayDifference), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(null, null, hourOne, hourTwo, dayDifference), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(null, dateFormats, null, hourTwo, dayDifference), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(null,dateFormats, hourOne, null, dayDifference), false);
                            } else if (order == 4) {
                                combinations.put(new TimeDifferenceTestCaseInfo(null, dateFormats, hourOne, hourTwo, dayDifference), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(status, null, hourOne, hourTwo, dayDifference), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(status,dateFormats, null, hourTwo, dayDifference), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(status, dateFormats, hourOne, null, dayDifference), false);
                                combinations.put(new TimeDifferenceTestCaseInfo(status, dateFormats, hourOne, hourTwo, null), false);
                            } else if (order == 5) {
                                combinations.put(new TimeDifferenceTestCaseInfo(status, dateFormats, hourOne, hourTwo, dayDifference), false);
                            }
                        }
                    }
                }
            }
        }

        return generateHoursTestCaseInputs(combinations);
    }

    public static Stream<Arguments> generateHoursTestCaseInputs(HashMap<TimeDifferenceTestCaseInfo, Boolean> combos){
        List<Arguments> args = new ArrayList<>();

        for (TimeDifferenceTestCaseInfo info: combos.keySet()) {
            if (combos.get(info)) {
                continue;
            }

            //this is if the order is 2 or 3 to fill in the remaining values
            DateHelper.DateFormats dateFormats = info.dateFormats();
            TimeDifference status = info.status();
            HourValidity validityOne = info.validityOne();
            HourValidity validityTwo = info.validityTwo();
            DayDifference dayDifference = info.dayDifference();

            if (dateFormats == null) {
                dateFormats = DateHelper.DateFormats.values()[0];
            }

            if (status == null) {
                status = TimeDifference.EQUALS_TO;
            }

            if (validityOne == null) {
                validityOne = HourValidity.VALID;
            }

            if (validityTwo == null) {
                validityTwo = HourValidity.VALID;
            }
            if (dayDifference == null){
                dayDifference = DayDifference.SAME_DAY;
            }

            TimeDifferenceTestCaseInfo testCase = new TimeDifferenceTestCaseInfo(status, dateFormats, validityOne, validityTwo, dayDifference);

            Calendar calendar = Calendar.getInstance();
            calendar.clear();
            calendar.set(2002, Calendar.AUGUST, 21, 17, 30);

            String oldString = dateFormats.getDateFormat();
            String newString = dateFormats.getDateFormat();

            switch(validityOne) {
                case VALID -> {}
                case HOUR_OVER_24 -> oldString = oldString.replace("hh", "'25'");
                case NEGATIVE_HOUR -> oldString = oldString.replace("hh", "'-1'");
                case OTHER_INVALID -> oldString = oldString.replace("hh", "'sdfggdsfgsdf'");
            }

            switch(validityTwo) {
                case VALID -> {}
                case HOUR_OVER_24 -> newString = newString.replace("hh", "'25'");
                case NEGATIVE_HOUR -> newString = newString.replace("hh", "'-1'");
                case OTHER_INVALID -> newString = newString.replace("hh", "'sdfggdsfgsdf'");
            }

            SimpleDateFormat oldFormat = new SimpleDateFormat(oldString);
            SimpleDateFormat newFormat = new SimpleDateFormat(newString);

            //Set old date before modifying
            String oldDate = oldFormat.format(calendar.getTime());

            switch(status) {
                case EQUALS_TO -> {}
                case LESS_THAN -> calendar.add(Calendar.MINUTE, -67);
                case GREATER_THAN -> calendar.add(Calendar.MINUTE, 67);
            }

            switch(dayDifference) {
                case SAME_DAY -> {}
                case DIFFERENT_DAY -> calendar.add(Calendar.DATE, 2);
            }


            String newDate = newFormat.format(calendar.getTime());

            List<TimeDifferenceTestCaseInfo> coveredCombos = combos.keySet().stream().filter(
                    key -> (
                            ((key.dateFormats() == null) || (key.dateFormats() == testCase.dateFormats())) &&
                                    ((key.validityOne() == null) || (key.validityOne() == testCase.validityOne())) &&
                                    ((key.validityTwo() == null) || (key.validityTwo() == testCase.validityTwo())) &&
                                    ((key.status() == null) || (key.status() == testCase.status())) &&
                                            ((key.dayDifference() == null) || (testCase.dayDifference() == key.dayDifference()))
                    )
            ).toList();

            for (TimeDifferenceTestCaseInfo key: coveredCombos) {
                combos.put(key, true);
            }


            args.add(Arguments.of(oldDate, newDate, dateFormats));


        }
        return args.stream();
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
    @MethodSource("generateMinutesBetweenTestInputs")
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
    @MethodSource("generateDaysBetweenTestInputs")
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
}
