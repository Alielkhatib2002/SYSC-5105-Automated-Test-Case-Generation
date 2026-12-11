package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DateHelper;
import org.junit.jupiter.params.provider.Arguments;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

/**
 * @author Hasan Al-Hasoo
 *
 */
public class ParseAnyDateTest {

    /**
     * Generates a stream of input testcases for Parse any Date
     * @return stream of cases
     */
    public static Stream<Arguments> parseAnyDateCombinations(){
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
}
