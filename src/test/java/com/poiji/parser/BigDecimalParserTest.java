package com.poiji.parser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BigDecimalParserTest {

    @Mock
    private NumberFormat numberFormat;

    @Mock
    private DecimalFormat decimalFormat;

    @Mock
    private NumberParser delegate;

    private BigDecimalParser bigDecimalParser;

    @BeforeEach
    void setUp() {
        when(numberFormat instanceof DecimalFormat).thenReturn(true);
        when((DecimalFormat) numberFormat).thenReturn(decimalFormat);
        doReturn(decimalFormat).when(decimalFormat).setParseBigDecimal(anyBoolean());
        bigDecimalParser = new BigDecimalParser(numberFormat);
    }

    @Test
    void testParse_ValidValue_ReturnsCorrectBigDecimal() {
        BigDecimal expected = new BigDecimal("123.45");
        when(delegate.parse(anyString())).thenReturn(expected);

        BigDecimal result = bigDecimalParser.parse("123.45");

        assertEquals(expected, result);
    }

    @Test
    void testParse_NullValue_ThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> bigDecimalParser.parse(null));
    }

    @Test
    void testParse_EmptyString_ReturnsZero() {
        BigDecimal expected = BigDecimal.ZERO;
        when(delegate.parse(anyString())).thenReturn(expected);

        BigDecimal result = bigDecimalParser.parse("");

        assertEquals(expected, result);
    }

    @Test
    void testGetDecimalFormatInstance_CallsSetParseBigDecimal() {
        when(numberFormat instanceof DecimalFormat).thenReturn(true);
        when((DecimalFormat) numberFormat).thenReturn(decimalFormat);

        BigDecimalParser parser = new BigDecimalParser(numberFormat);

        verify(decimalFormat).setParseBigDecimal(true);
    }

    @Test
    void testParse_NegativeValue_ReturnsCorrectBigDecimal() {
        BigDecimal expected = new BigDecimal("-987.65");
        when(delegate.parse(anyString())).thenReturn(expected);

        BigDecimal result = bigDecimalParser.parse("-987.65");

        assertEquals(expected, result);
    }

    @Test
    void testParse_ZeroValue_ReturnsZero() {
        BigDecimal expected = BigDecimal.ZERO;
        when(delegate.parse(anyString())).thenReturn(expected);

        BigDecimal result = bigDecimalParser.parse("0");

        assertEquals(expected, result);
    }

    @Test
    void testParse_LargeValue_ReturnsCorrectBigDecimal() {
        BigDecimal expected = new BigDecimal("999999999.999999");
        when(delegate.parse(anyString())).thenReturn(expected);

        BigDecimal result = bigDecimalParser.parse("999999999.999999");

        assertEquals(expected, result);
    }

    @Test
    void testParse_WithScientificNotation_ReturnsCorrectBigDecimal() {
        BigDecimal expected = new BigDecimal("1.23E+5");
        when(delegate.parse(anyString())).thenReturn(expected);

        BigDecimal result = bigDecimalParser.parse("1.23E+5");

        assertEquals(expected, result);
    }
}