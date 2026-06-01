package com.poiji.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PoijiMultiRowExceptionTest {

    private List<PoijiRowSpecificException> mockErrors;

    @BeforeEach
    void setUp() {
        mockErrors = new ArrayList<>();
        mockErrors.add(new PoijiMultiRowException.PoijiRowSpecificException("col1", "field1", 1));
        mockErrors.add(new PoijiMultiRowException.PoijiRowSpecificException("col2", "field2", 2));
    }

    @Test
    void testConstructorWithValidArguments() {
        String message = "Multiple row errors occurred";
        PoijiMultiRowException exception = new PoijiMultiRowException(message, mockErrors);

        assertEquals(message, exception.getMessage());
        assertEquals(mockErrors, exception.getErrors());
    }

    @Test
    void testGetErrorsReturnsImmutableList() {
        PoijiMultiRowException exception = new PoijiMultiRowException("test", mockErrors);
        List<PoijiRowSpecificException> errors = exception.getErrors();

        assertNotNull(errors);
        assertSame(mockErrors, errors);
    }

    @Test
    void testPoijiRowSpecificExceptionConstructorSetsCorrectValues() {
        String columnName = "testColumn";
        String fieldName = "testField";
        Integer rowNum = 42;

        PoijiMultiRowException.PoijiRowSpecificException rowException =
                new PoijiMultiRowException.PoijiRowSpecificException(columnName, fieldName, rowNum);

        assertEquals(columnName, rowException.getColumnName());
        assertEquals(fieldName, rowException.getFieldName());
        assertEquals(rowNum, rowException.getRowNum());
        assertTrue(rowException.getMessage().contains(columnName));
        assertTrue(rowException.getMessage().contains(fieldName));
        assertTrue(rowException.getMessage().contains(rowNum.toString()));
    }

    @Test
    void testPoijiRowSpecificExceptionMessageFormat() {
        PoijiMultiRowException.PoijiRowSpecificException rowException =
                new PoijiMultiRowException.PoijiRowSpecificException("email", "userEmail", 5);

        String expectedMessage = "Cell value of column 'email' is null," +
                " so cannot be applied to mandatory field 'userEmail'. ;Row 5";

        assertEquals(expectedMessage, rowException.getMessage());
    }

    @Test
    void testPoijiMultiRowExceptionWithNullErrors() {
        PoijiMultiRowException exception = new PoijiMultiRowException("Test message", null);

        assertNull(exception.getErrors());
    }

    @Test
    void testPoijiRowSpecificExceptionWithNullValues() {
        PoijiMultiRowException.PoijiRowSpecificException rowException =
                new PoijiMultiRowException.PoijiRowSpecificException(null, null, null);

        assertNull(rowException.getColumnName());
        assertNull(rowException.getFieldName());
        assertNull(rowException.getRowNum());
        assertTrue(rowException.getMessage().contains("null"));
    }

    @Test
    void testPoijiMultiRowExceptionWithEmptyErrorList() {
        List<PoijiRowSpecificException> emptyErrors = new ArrayList<>();
        PoijiMultiRowException exception = new PoijiMultiRowException("Empty errors", emptyErrors);

        assertNotNull(exception.getErrors());
        assertTrue(exception.getErrors().isEmpty());
    }

    @Test
    void testPoijiRowSpecificExceptionWithSpecialCharactersInNames() {
        PoijiMultiRowException.PoijiRowSpecificException rowException =
                new PoijiMultiRowException.PoijiRowSpecificException("col@#$", "field_123", 100);

        assertEquals("col@#$", rowException.getColumnName());
        assertEquals("field_123", rowException.getFieldName());
        assertEquals(100, rowException.getRowNum());
    }
}