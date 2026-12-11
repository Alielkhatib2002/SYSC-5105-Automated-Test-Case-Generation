package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DataHelperTests.enums.DateBlock;
import org.TestCaseGeneration.cases.DataHelperTests.enums.LeapYearStatus;
import org.junit.jupiter.params.provider.Arguments;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class GetTomorrowTest {
    /**
     * @author Hasan Al-Hasoo
     * Generates test cases for getting tomorrow's date utilizing DateBlock and LeapYearStatus enums.
     * @return test cases containing today and tomorrow's dates.
     */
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
}
