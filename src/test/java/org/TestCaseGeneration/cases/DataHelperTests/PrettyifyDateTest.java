package org.TestCaseGeneration.cases.DataHelperTests;


import org.TestCaseGeneration.cases.DataHelperTests.enums.Date;
import org.TestCaseGeneration.cases.DataHelperTests.enums.InputType;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Time;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Validity;
import org.TestCaseGeneration.cases.DataHelperTests.records.TestCaseInfo;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Stream;

import static org.TestCaseGeneration.cases.DateHelper.prettifyDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * @author Ali El-Khatib
 */
public class PrettyifyDateTest {



    /**
     * Ensure the combination of blocks is valid
     * @param type
     * @param valid
     * @param date
     * @param time
     * @return true if valid combo
     */
    private static boolean isValidCombo(InputType type, Validity valid, Date date, Time time) {
        if (valid == Validity.INVALID) {
            return type == InputType.STRING && date == null && time == null;
        }

        return date != null && time != null;
    }


    /**
     *  Generates combinations that will be used by the test case generator to build test cases. This supports conbinatorial
     *  and category partition as 4 are the maximum order, and 2 is pairwise. The test combos are mostly making sure
     *  that the specific behaviour is being covered
     * @return combos
     */
    static LinkedHashMap<TestCaseInfo, Boolean> generateCombos(int order) {
        LinkedHashMap<TestCaseInfo, Boolean> combos = new LinkedHashMap<>();

        for (InputType type: InputType.values()) {
            for (Validity valid: Validity.values()) {
                if (valid == Validity.INVALID) {
                    if (isValidCombo(type, valid, null, null)) {
                        combos.put(new TestCaseInfo(type, valid, null, null), false);
                    }
                } else {
                    for (Date date: Date.values()) {
                        for (Time time: Time.values()) {
                            if (!isValidCombo(type, valid, date, time)) {
                                continue;
                            }
                            if (order == 2) {
                                combos.put(new TestCaseInfo(type, valid, null, null), false);
                                combos.put(new TestCaseInfo(type, null, date, null), false);
                                combos.put(new TestCaseInfo(type, null, null, time), false);
                                combos.put(new TestCaseInfo(null, valid, date, null), false);
                                combos.put(new TestCaseInfo(null, valid, null, time), false);
                                combos.put(new TestCaseInfo(null, null, date, time), false);

                            } else if (order == 3) {
                                combos.put(new TestCaseInfo(type, valid, date, null), false);
                                combos.put(new TestCaseInfo(type, valid, null, time), false);
                                combos.put(new TestCaseInfo(type, null, date, time), false);
                                combos.put(new TestCaseInfo(null, valid, date, time), false);

                            } else if (order == 4) {
                                combos.put(new TestCaseInfo(type, valid, date, time), false);
                            }
                        }
                    }
                }


            }
        }

        return combos;
    }

    /**
     * Uses generated combos from generateCombos as an input into the utility function from DateHelperUtility
     *
     * @return a stream to be used by the parameterized test
     */
    public static Stream<Arguments> generateTestCaseInputs(int order) {
        return DateHelperUtility.generateTestCaseInputs(PrettyifyDateTest.generateCombos(order));
    }



}
