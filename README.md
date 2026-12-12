ALL CHARACTERISTIC UTILIZATIONS:

DateHelperCombinatorialTest:

parseAnyDateCombinations [Dateformats]
generateGetTomorrrowCombinations[DateBlock, LeepYearStatus]
generateTimeCombinations [Hour, Minute, SecondsBlock, DateBlock]
parseDateGenerator [DateValidity, DateFormats]

--------------------------------------------------------------------
DateAndTimeTest:

isValidCombo[Validity, InputType, Time]
generateCombos [InputType, Validity, Time]

--------------------------------------------------------------------
DateHelperUtility:
generateTimeStampLong [TestCaseInfo]
generateTimeStampString [TestCaseInfo]
generateTestCaseInputs [TestCaseInfo]

--------------------------------------------------------------------
GetDesiredFormatTest
generateTestCaseInputs [TestCaseInfo, Dateformats]

--------------------------------------------------------------------
GetTomorrowTest:
generateGetTomorrrowCombinations [DateBlock, LeepYearStatus]

--------------------------------------------------------------------
ParseAnyDateTest:
parseAnyDateCombinations [DateFormats]

--------------------------------------------------------------------
ParseDateTest:
parseDateGenerator [DateValidity, DateFormats]

--------------------------------------------------------------------
PrettyifyDateTest:
isValidCombo [InputType, Validity, Date, Time]
generateCombos [InputType, Validity, Time, Date, TestCaseInfo]

--------------------------------------------------------------------
TimeDifferenceTest
generateTimeDifferenceInputs [TimeDifferenceTestCaseInfo, TimeDifference, DateFormats, HourValidity, DayDifference]
generateTimeDifferenceTestCaseInputs [TimeDifferenceTestCaseInfo]


TimeOnlyTest:
generateTimeCombinations [Hour, Minutes, SecondsBlock, DateBlock]
generateCharacteristicCombos [TimeTestCaseInfo]


--------------------------------------------------------------------
ALL RECORDS: 

DateOnlyTestCaseInfo:
DateFormat, Day,  Month, Year

TestCaseInfo:
InputType, Validity, Date, Time

TimeDifferenceTestCaseInfo:
TimeDifference, DateFormats, HourValidity, HourValidity, DayDifference

TimeTestCaseInfo:
DateBlock, Hour, Minute, SecondsBlock

----------------------------------------------------------------

ALL CHARACTERISTICS [DATEHELPER]:

Date:
BEFORE_TODAY, TODAY, AFTER_TODAY

DateBlock:
NORMAL_DAY, END_MONTH, LEAP_DAY, END_YEAR

DateValidity:
VALID, INVALID

DayDifferennce:
SAME_DAY, DIFFERENT_DAY

Hour: 
MORNING, AFTERNOON, NOON, MIDNIGHT, NIGHT

HourValidity:
NEGATIVE_HOUR, HOUR_OVER_24, OTHER_INVALID, VALID

InputType:
LONG, STRING

LeapYearStatus:
LEAP_YEAR, NOT_LEAP_YEAR

Minute:
MINUTE_ZERO, ONE_MINUTE_AFTER_START, MIDDLE_MINUTE_IN_HOUR, END_MINUTE_IN_HOUR

SecondsBlock:
START, MIDDLE, END

Time: 
RIGHT_BEFORE_MIDNIGHT, MIDNIGHT, RIGHT_BEFORE_NOON, NOON

TimeDifference:
LESS_THAN, EQUALS_TO, GREATER_THAN

Validity:
VALID, INVALID
