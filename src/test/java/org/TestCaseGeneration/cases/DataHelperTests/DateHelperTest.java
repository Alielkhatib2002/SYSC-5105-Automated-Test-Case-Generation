package org.TestCaseGeneration.cases.DataHelperTests;

import org.TestCaseGeneration.cases.DateHelper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class DateHelperTest {

    @Test
    void testPrettifyDate() {
        assertDoesNotThrow(() ->
                DateHelper.prettifyDate(System.currentTimeMillis()));
    }
}