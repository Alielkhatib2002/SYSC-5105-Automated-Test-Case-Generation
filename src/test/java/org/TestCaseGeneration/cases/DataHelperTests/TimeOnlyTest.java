package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DataHelperTests.enums.DateBlock;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Hour;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Minute;
import org.TestCaseGeneration.cases.DataHelperTests.enums.SecondsBlock;
import org.TestCaseGeneration.cases.DataHelperTests.records.TimeTestCaseInfo;
import org.junit.jupiter.params.provider.Arguments;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Stream;

public class TimeOnlyTest {
    /**
     * @author Hasan Al-Hasoo
     * Generates combinations of order 2, 3, and 4 regarding the characteristic blocks: Hour, Minuite,
     * SecondsBlock and DateBlock.
     * @return Hashmap containing generated combinations and coverage status which is all initally set to false
     */
    public static HashMap<TimeTestCaseInfo, Boolean> generateTimeCombinations(int order) {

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

    public static Stream<Arguments> generateCharacteristicCombos(int order){

        HashMap<TimeTestCaseInfo, Boolean> combinations = generateTimeCombinations(order);
        List<Arguments> testCases = new ArrayList<>();

        for (TimeTestCaseInfo test: combinations.keySet()){

            if(combinations.get(test)){ //skip test case
                continue;
            }

            SecondsBlock secondsBlock = test.secondsBlock() == null ? SecondsBlock.START : test.secondsBlock();
            Minute minute = test.minute() == null ? Minute.MINUTE_ZERO: test.minute();
            DateBlock dateBlock = test.dateBlock() == null ? DateBlock.NORMAL_DAY : test.dateBlock();
            Hour hour = test.hour() == null ? Hour.MIDNIGHT : test.hour();

            for (TimeTestCaseInfo keyVal: combinations.keySet()) { //searches keyspace and marks covered combos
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
