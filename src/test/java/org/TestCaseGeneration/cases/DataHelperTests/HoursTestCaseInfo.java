package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DataHelperTests.enums.DayDifference;
import org.TestCaseGeneration.cases.DataHelperTests.enums.HourValidity;
import org.TestCaseGeneration.cases.DataHelperTests.enums.TimeDifference;
import org.TestCaseGeneration.cases.DataHelperTests.enums.Validity;
import org.TestCaseGeneration.cases.DateHelper;

public record HoursTestCaseInfo(TimeDifference status, DateHelper.DateFormats dateFormats, HourValidity validityOne, HourValidity validityTwo, DayDifference dayDifference) {

}
