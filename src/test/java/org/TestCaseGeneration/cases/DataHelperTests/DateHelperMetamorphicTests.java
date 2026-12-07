package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DateHelper.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.TestCaseGeneration.cases.DateHelper.getDesiredFormat;
import static org.TestCaseGeneration.cases.DateHelper.parseDate;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DateHelperMetamorphicTests {

     private static Stream<Arguments> generateParseAfterDesiredFormatArgs(){
        long timestamp = 1796601808; //Got this from timestamp generator online called bairesdev

         List<Arguments> args = new ArrayList<>();
        for (DateFormats format: DateFormats.values()) {
            args.add(Arguments.of(format, timestamp));

        }
        return args.stream();
    }

    @ParameterizedTest
    @MethodSource("generateParseAfterDesiredFormatArgs")
    void testParseAfterGetDesiredFormat(DateFormats format, long timestamp){
        String date = getDesiredFormat(format, timestamp);
        long timestampFromFormat = parseDate(date, format);
        String newDate = getDesiredFormat(format, timestampFromFormat);
        assertEquals(newDate, date);
    }
}
