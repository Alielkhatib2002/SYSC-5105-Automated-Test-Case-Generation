package org.TestCaseGeneration.cases.DataHelperTests.records;

import org.TestCaseGeneration.cases.DataHelperTests.enums.Date;
import org.TestCaseGeneration.cases.DataHelperTests.enums.InputType;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Time;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Validity;

/**
 * Record to store test case info
 * @param type
 * @param validity
 * @param date
 * @param time
 */
public record TestCaseInfo(InputType type, Validity validity,
                           Date date, Time time) {
}