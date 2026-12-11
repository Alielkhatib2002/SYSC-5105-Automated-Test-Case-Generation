package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DataHelperTests.enums.DateValidity;
import org.TestCaseGeneration.cases.DateHelper;
import org.junit.jupiter.params.provider.Arguments;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.stream.Stream;

/**
 * @author Hasan Al-Hasoo
 *
 */
public class ParseDateTest {

    /**
     * Generates a stream of input testcases for Parse Date
     * @return stream of cases
     */
    public static Stream<Arguments> parseDateGenerator(){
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
}
