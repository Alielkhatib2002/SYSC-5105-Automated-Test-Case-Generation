package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DataHelperTests.enums.Date;
import org.TestCaseGeneration.cases.DataHelperTests.enums.InputType;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Time;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Validity;

public record TestCaseInfo(InputType type, Validity validity,
                           Date date, Time time) {
}