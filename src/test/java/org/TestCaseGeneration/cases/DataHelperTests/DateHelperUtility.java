package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DataHelperTests.enums.*;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Date;
import org.TestCaseGeneration.cases.DateHelper;
import org.junit.jupiter.params.provider.Arguments;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Stream;
import java.util.Random;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Date;
import org.TestCaseGeneration.cases.DataHelperTests.enums.InputType;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Time;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Validity;
import org.junit.jupiter.params.provider.Arguments;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

/**
 * @author Ali El-Khatib
 */
public class DateHelperUtility {
    /**
     * Generates a timestamp based on blocks. Accepts Long
     * @param testCaseInfo
     * @return a timestamp
     */
    public static Map.Entry<Long, TestCaseInfo>  generateTimeStampLong(TestCaseInfo testCaseInfo) {
        int daysToAdd =
                switch (testCaseInfo.date()) {
                    case BEFORE_TODAY -> -1;
                    case TODAY -> 0;
                    case AFTER_TODAY -> 1;
                    case null, default -> 0;
                };

        int hour = 0;
        int min = 0;
        int second = 0;

        switch (testCaseInfo.time()) {
            case NOON ->  {
                hour = 12;
                min = 0;
                second = 0;
            }
            case MIDNIGHT ->  {
                hour = 0;
                min = 0;
                second = 0;
            }
            case RIGHT_BEFORE_NOON -> {
                hour = 11;
                min = 59;
                second = 59;
            }
            case RIGHT_BEFORE_MIDNIGHT -> {
                hour = 23;
                min = 59;
                second = 59;
            }
        };

        return Map.entry(LocalDate.now().plusDays(daysToAdd).atTime(hour, min, second).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), testCaseInfo);
    }

    /**
     * Generates a timestamp based on blocks. Accepts a string
     * @param testCaseInfo
     * @return a timestamp
     */
    public static Map.Entry<String, TestCaseInfo> generateTimeStampString(TestCaseInfo testCaseInfo) {
        if (testCaseInfo.validity() == Validity.INVALID) {
            return Map.entry("abc1234", testCaseInfo);
        }

        return Map.entry(String.valueOf(generateTimeStampLong(testCaseInfo).getKey()), testCaseInfo);
    }

    /**
     * Generates test case inputs from the given combinations. It returns a stream of agurments to be used by a
     * parameterized test
     * @param combos
     * @return a stream of test inputs
     */
    public static Stream<Arguments> generateTestCaseInputs(HashMap<TestCaseInfo, Boolean>  combos) {
        List<Arguments> args = new ArrayList<>();

        for (TestCaseInfo info: combos.keySet()) {
            if (combos.get(info)) {
                continue;
            }

            // has to check != Invalid because of the case where validity is null.
            if (info.validity() != Validity.INVALID) {
                info = new TestCaseInfo(
                        info.type() == null ? InputType.LONG : info.type(),
                        Validity.VALID,
                        info.date() == null ? Date.TODAY : info.date(),
                        info.time() == null ? Time.MIDNIGHT: info.time()
                );
            }

            Map.Entry<?, TestCaseInfo> timeStampInfo;
            if (info.type() == InputType.STRING) {
                timeStampInfo = generateTimeStampString(info);
            } else {
                timeStampInfo = generateTimeStampLong(info);

            }
            TestCaseInfo test = timeStampInfo.getValue();
            List<TestCaseInfo> coveredCombos = combos.keySet().stream().filter(
                    key -> (
                            ((key.type() == null) || (key.type() == test.type())) && ((key.validity() == null) || (key.validity() == test.validity())) && ((key.date() == null) || (key.date() == test.date())) && ((key.time() == null) || (key.time() == test.time()))

                    )
            ).toList();

            for (TestCaseInfo key: coveredCombos) {
                combos.put(key, true);
            }


            args.add(Arguments.of(timeStampInfo.getKey(), test));


        }
        return args.stream();
    }

    public static Stream<Arguments> generateHoursTestCaseInputs(HashMap<HoursTestCaseInfo, Boolean> combos){
        List<Arguments> args = new ArrayList<>();

        for (HoursTestCaseInfo info: combos.keySet()) {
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

            HoursTestCaseInfo testCase = new HoursTestCaseInfo(status, dateFormats, validityOne, validityTwo, dayDifference);

            Calendar calendar = Calendar.getInstance();
            calendar.clear();
            calendar.set(2002, Calendar.AUGUST, 21, 17, 30);

            SimpleDateFormat format = new SimpleDateFormat(dateFormats.getDateFormat(), Locale.getDefault());

            String old = format.format(calendar.getTime());

            switch (status) {
                case EQUALS_TO -> {
                }
                case LESS_THAN -> calendar.add(Calendar.HOUR_OF_DAY, -1);
                case GREATER_THAN -> calendar.add(Calendar.HOUR_OF_DAY, 1);
            }

            switch(dayDifference){
                case SAME_DAY -> {
                }
                case DIFFERENT_DAY -> {
                    int randomNumDaysAdded = new Random().nextInt(365) + 1;
                    calendar.add(Calendar.DATE, randomNumDaysAdded);
                }
            }

            String newDate = format.format(calendar.getTime());

            if (validityOne == HourValidity.HOUR_OVER_24) {
                old = "25:00";
            }
            else if (validityOne == HourValidity.NEGATIVE_HOUR) {
                old = "-1:00";
            }
            else if(validityOne == HourValidity.OTHER_INVALID) {
                old = "INVALID";
            }

            if (validityTwo == HourValidity.HOUR_OVER_24) {
                newDate = "25:00";
            }
            else if (validityTwo == HourValidity.NEGATIVE_HOUR) {
                newDate = "-1:00";
            }
            else if(validityTwo == HourValidity.OTHER_INVALID) {
                newDate = "INVALID";
            }

            List<HoursTestCaseInfo> coveredCombos = combos.keySet().stream().filter(
                    key -> (
                            ((key.dateFormats() == null) || (key.dateFormats() == testCase.dateFormats())) && ((key.validityOne() == null) || (key.validityOne() == testCase.validityOne())) && ((key.validityTwo() == null) || (key.validityTwo() == testCase.validityTwo())) && ((key.status() == null) || (key.status() == testCase.status()) && ((key.dayDifference() == null) || (testCase.dayDifference() == key.dayDifference())))
                    )
            ).toList();

            for (HoursTestCaseInfo key: coveredCombos) {
                combos.put(key, true);
            }


            args.add(Arguments.of(old, newDate, dateFormats));


        }
        return args.stream();
    }


    public static Stream<Arguments> generateCharacteristicCombos(){

        HashMap<GetTimeTestCaseInfo, Boolean> combinations = DataHelperCombinatorialTest.generateTimeCombinations();
        List<Arguments> testCases = new ArrayList<>();

        for (GetTimeTestCaseInfo test: combinations.keySet()){

            if(combinations.get(test)){ //skip test case
                continue;
            }

            SecondsBlock secondsBlock = test.secondsBlock() == null ? SecondsBlock.START : test.secondsBlock();
            Minute minute = test.minute() == null ? Minute.MINUTE_ZERO: test.minute();
            DateBlock dateBlock = test.dateBlock() == null ? DateBlock.NORMAL_DAY : test.dateBlock();
            Hour hour = test.hour() == null ? Hour.MIDNIGHT : test.hour();

            for (GetTimeTestCaseInfo keyVal: combinations.keySet()) { //searches keyspace and marks covered combos
                if ((keyVal.dateBlock() == null || keyVal.dateBlock() == dateBlock)
                        &&
                        (keyVal.hour() == null || keyVal.hour() == hour) && (keyVal.secondsBlock() == null ||
                        keyVal.secondsBlock() == secondsBlock) && (keyVal.minute() == minute || keyVal.minute() == null)) {
                    combinations.put(keyVal, true);
                }
            }

            int minBlock = switch (minute){
                case MINUTE_ZERO -> 0;
                case ONE_MINUTE_AFTER_START -> 1;
                case MIDDLE_MINUTE_IN_HOUR -> 30;
                case END_MINUTE_IN_HOUR -> 59;
            };

            int second = switch (secondsBlock){
                case START -> 0;
                case MIDDLE -> 29;
                case END -> 59;
            };

            int hourBlock = switch (hour){
                case MORNING -> 1;
                case AFTERNOON -> 13;
                case NOON -> 12;
                case MIDNIGHT -> 0;
                case NIGHT -> 23;
            };

            int[] date = switch (dateBlock){
                case NORMAL_DAY -> new int[]{2025, 7, 23};
                case LEAP_DAY -> new int[] {2028, 2, 29};
                case END_YEAR -> new int[]{2026, 12, 31};
                case END_MONTH -> new int[]{2020, 8, 31};
            };

            Calendar cal = Calendar.getInstance(); //Ali so you don't get confused: we do this to get the date now, and we clear its contents to create the Calendar object with no fields
            cal.clear();
            cal.set(date[0], date[1] - 1, date[2], hourBlock, minBlock, second);

            long timeValMillis = cal.getTimeInMillis();

            testCases.add(Arguments.of(timeValMillis));
        }

        return testCases.stream();

    }
}
