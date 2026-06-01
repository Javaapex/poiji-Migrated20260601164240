package com.poiji.parser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.text.NumberFormat;
import java.text.ParsePosition;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NumberParserTest {

    @Mock
    private NumberFormat numberFormat;

    private NumberParser numberParser;

    @BeforeEach
    void setUp() {
        numberParser = new NumberParser(numberFormat);
    }

    @Test
    void parse_shouldThrowNumberFormatException_whenValueIsNull() {
        assertThrows(NumberFormatException.class, () -> numberParser.parse(null));
    }

    @Test
    void parse_shouldThrowNumberFormatException_whenValueIsBlank() {
        assertThrows(NumberFormatException.class, () -> numberParser.parse("   "));
    }

    @Test
    void parse_shouldReturnParsedNumber_whenValueIsValid() {
        String value = "123.45";
        Number expected = 123.45;

        when(numberFormat.parse(value, any(ParsePosition.class))).thenAnswer(invocation -> {
            ParsePosition position = invocation.getArgument(1);
            position.setIndex(value.length());
            return expected;
        });

        Number result = numberParser.parse(value);

        assertEquals(expected, result);
    }

    @Test
    void parse_shouldThrowNumberFormatException_whenParsingFailsDueToIncompleteParse() {
        String value = "123.45abc";

        when(numberFormat.parse(value, any(ParsePosition.class))).thenAnswer(invocation -> {
            ParsePosition position = invocation.getArgument(1);
            position.setIndex(5); // Only part of the string was parsed
            return 123.45;
        });

        assertThrows(NumberFormatException.class, () -> numberParser.parse(value));
    }

    @Test
    void parse_shouldThrowNumberFormatException_whenParsingHasErrorIndex() {
        String value = "invalid";

        when(numberFormat.parse(value, any(ParsePosition.class))).thenAnswer(invocation -> {
            ParsePosition position = invocation.getArgument(1);
            position.setErrorIndex(2);
            return null;
        });

        assertThrows(NumberFormatException.class, () -> numberParser.parse(value));
    }

    @Test
    void parseNumber_shouldThrowNumberFormatException_whenValueIsNull() {
        assertThrows(NumberFormatException.class, () -> NumberParser.parseNumber(null, numberFormat));
    }

    @Test
    void parseNumber_shouldThrowNumberFormatException_whenValueIsBlank() {
        assertThrows(NumberFormatException.class, () -> NumberParser.parseNumber("   ", numberFormat));
    }

    @Test
    void parseNumber_shouldReturnParsedNumber_whenParsingSucceeds() {
        String value = "999";
        Number expected = 999L;

        when(numberFormat.parse(value, any(ParsePosition.class))).thenAnswer(invocation -> {
            ParsePosition position = invocation.getArgument(1);
            position.setIndex(value.length());
            return expected;
        });

        Number result = NumberParser.parseNumber(value, numberFormat);

        assertEquals(expected, result);
    }

    @Test
    void isParsingError_shouldReturnTrue_whenErrorIndexIsSet() {
        ParsePosition position = new ParsePosition(0);
        position.setErrorIndex(2);

        assertTrue(NumberParser.isParsingError(position, "test"));
    }

    @Test
    void isParsingError_shouldReturnTrue_whenIndexDoesNotMatchLength() {
        ParsePosition position = new ParsePosition(0);
        position.setIndex(2); // Only part of string parsed

        assertTrue(NumberParser.isParsingError(position, "test"));
    }

    @Test
    void isParsingError_shouldReturnFalse_whenParsingIsCompleteAndNoError() {
        ParsePosition position = new ParsePosition(0);
        position.setIndex(4); // Full length parsed

        assertFalse(NumberParser.isParsingError(position, "test"));
    }
}