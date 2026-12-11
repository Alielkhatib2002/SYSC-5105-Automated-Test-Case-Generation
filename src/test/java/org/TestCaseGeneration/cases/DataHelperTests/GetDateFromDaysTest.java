package org.TestCaseGeneration.cases.DataHelperTests;

import org.junit.jupiter.params.provider.Arguments;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class GetDateFromDaysTest {
    /**
     * Generates test cases using positive, negative and zero day offsets.
     * 1 is for boundary, 8 is
     * @return stream of cases containing days
     */
    public static Stream<Arguments> dateInputGenerator (){
        List<Arguments> testCases = new ArrayList<>();

        int [] blocks = {-366, -31, -8, -1, 0, 1, 8, 30, 366};

        for (int dayVal: blocks){
            testCases.add(Arguments.of(dayVal));
        }

        return testCases.stream();
    }
}
