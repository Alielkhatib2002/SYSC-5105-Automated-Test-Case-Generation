Quadratic Solver Characteristics and Blocks
| Chracteristics | Blocks | constraints |
| --- | --- | -- |
| a value | Negative, Zero, Positive, Invalid | Invalid means ResultType=NULL |
| b value | Negative, Zero, Positive, Invalid | Invalid means ResultType=NULL |
| c value | Negative, Zero, Positive, Invalid | Invalid means ResultType=NULL |
| Result Type | One Root, Two Roots, Complex Roots, Null | Null means a, b, or c is INVALID | 

Quadratic Validate Input Characteristics and Blocks
| Chracteristics | Blocks | constraints |
| --- | --- | -- |
| input value | overflow, no overflow |

Date Helper Characteristics and Blocks.

PrettyifyDate Characteristics and Blocks
| Chracteristics | Blocks | constraints |
| --- | --- | -- |
| Validity | Valid, Invalid | Invalid means type is String |
| Type | Long, String | |
| Date | Negative, Zero, Positive, Invalid | Invalid is combined with String and Invalid validity|
| Time | Right Before Midnight, Midnight, Right Before Noon, Noon |

GetDateAndTime Characteristics and Blocks
| Chracteristics | Blocks | constraints |
| --- | --- | -- |
| Validity | Valid, Invalid | Invalid means type is String |
| Type | Long, String | |
| Date | Negative, Zero, Positive, Invalid | Invalid is combined with String and Invalid validity|


GetDateOnly Characteristics and Blocks
| Chracteristics | Blocks | constraints |
| --- | --- | -- |
| Date | Negative, Zero, Positive, Invalid | 
| Time | Right Before Midnight, Midnight, Right Before Noon, Noon |

GetTimeOnly Characteristics and Blocks
| Chracteristics | Blocks | constraints |
| --- | --- | -- |
| Date | NORMAL_DAY, END_MONTH, LEAP_DAY, END_YEAR | 
| Hour |  MORNING, AFTERNOON, NOON, MIDNIGHT, NIGHT |
| Min | MINUTE_ZERO, ONE_MINUTE_AFTER_START, MIDDLE_MINUTE_IN_HOUR, END_MINUTE_IN_HOUR |
| Seconds | START, MIDDLE, END |

GetTomorrow Characteristics and Blocks
| Chracteristics | Blocks | constraints |
| --- | --- | -- |
| Date | NORMAL_DAY, END_MONTH, LEAP_DAY, END_YEAR | Leap day has to occur during leap year |
| LeapYearStatus |  LEAP_YEAR, NOT_LEAP_YEAR |

ParseAnyDate Characteristics and Blocks
| Chracteristics | Blocks | constraints |
| --- | --- | -- |
| DateValidity | VALID, INVALID |
| DateFormat | all 40+ formats in DateHelper enum |

ParseAnyDate Characteristics and Blocks
| Chracteristics | Blocks | constraints |
| --- | --- | -- |
| DateFormat | all 40+ formats in DateHelper enum |

GetHoursBetweenTwoDates, GetMinutesBetweenTwoDates, GetHoursDaysTwoDates Characteristics and Blocks
| Chracteristics | Blocks | constraints |
| --- | --- | -- |
| DateFormat | all 40+ formats in DateHelper enum |
| Hour Validity of 1st date | Negative Hour, Hour Over24, Other Invalid, Valid |
| Hour Validity of 2nd date | Negative Hour, Hour Over24, Other Invalid, Valid |
| Time Difference | Less Than, Equals To, Greater Than |
| Day Difference | Same Day, Different Day |

GetDesiredFormat Characteristics and Blocks
| Chracteristics | Blocks | constraints |
| --- | --- | -- |
| Date | Negative, Zero, Positive, Invalid |
| Time | Right Before Midnight, Midnight, Right Before Noon, Noon |


Others that were testing only had 1 characteristic, and did not really need blocks.
