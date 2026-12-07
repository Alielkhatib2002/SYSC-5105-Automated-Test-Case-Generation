package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DataHelperTests.enums.*;

public record TimeTestCaseInfo(
        DateBlock dateBlock,
        Hour hour,
        Minute minute,
        SecondsBlock secondsBlock,
        DayDifference dayDifference
) {}