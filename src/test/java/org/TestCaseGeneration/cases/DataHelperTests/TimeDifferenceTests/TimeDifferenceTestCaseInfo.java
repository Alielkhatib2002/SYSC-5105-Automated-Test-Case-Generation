package org.TestCaseGeneration.cases.DataHelperTests.TimeDifferenceTests;

import org.TestCaseGeneration.cases.DataHelperTests.enums.DayDifference;
import org.TestCaseGeneration.cases.DataHelperTests.enums.HourValidity;
import org.TestCaseGeneration.cases.DataHelperTests.enums.TimeDifference;
import org.TestCaseGeneration.cases.DateHelper;

public record TimeDifferenceTestCaseInfo(TimeDifference status, DateHelper.DateFormats dateFormats, HourValidity validityOne, HourValidity validityTwo, DayDifference dayDifference) {

}
