```java
package com.poiji.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DefaultCastingErrorTest {

    @Mock
    private Exception exception;

    @InjectMocks
    private DefaultCastingError defaultCastingError;

    @BeforeEach
    void setup() {
        defaultCastingError = new DefaultCastingError("value", "default", "sheetName", 1, 1, exception);
    }

    @Test
    void testGetValue() {
        String result = defaultCastingError.getValue();
        assertThat(result).isEqualTo("value");
    }

    @Test
    void testGetValueNull() {
        defaultCastingError.setValue(null);
        String result = defaultCastingError.getValue();
        assertThat(result).isNull();
    }

    @Test
    void testGetDefaultValue() {
        Object result = defaultCastingError.getDefaultValue();
        assertThat(result).isEqualTo("default");
    }

    @Test
    void testGetDefaultValueNull() {
        defaultCastingError.setDefaultValue(null);
        Object result = defaultCastingError.getDefaultValue();
        assertThat(result).isNull();
    }

    @Test
    void testGetSheetName() {
        String result = defaultCastingError.getSheetName();
        assertThat(result).isEqualTo("sheetName");
    }

    @Test
    void testGetRow() {
        int result = defaultCastingError.getRow();
        assertThat(result).isEqualTo(1);
    }

    @Test
    void testGetColumn() {
        int result = defaultCastingError.getColumn();
        assertThat(result).isEqualTo(1);
    }

    @Test
    void testGetException() {
        Exception result = defaultCastingError.getException();
        assertThat(result).isSameAs(exception);
    }

    @Test
    void testGetExceptionNull() {
        defaultCastingError.setException(null);
        Exception result = defaultCastingError.getException();
        assertThat(result).isNull();
    }

    @Test
    void testConstructor() {
        DefaultCastingError defaultCastingError = new DefaultCastingError("value", "default", "sheetName", 1, 1, exception);
        assertThat(defaultCastingError.getValue()).isEqualTo("value");
        assertThat(defaultCastingError.getDefaultValue()).isEqualTo("default");
        assertThat(defaultCastingError.getSheetName()).isEqualTo("sheetName");
        assertThat(defaultCastingError.getRow()).isEqualTo(1);
        assertThat(defaultCastingError.getColumn()).isEqualTo(1);
        assertThat(defaultCastingError.getException()).isSameAs(exception);
    }

    @Test
    void testConstructorNull() {
        DefaultCastingError defaultCastingError = new DefaultCastingError(null, null, null, 1, 1, exception);
        assertThat(defaultCastingError.getValue()).isNull();
        assertThat(defaultCastingError.getDefaultValue()).isNull();
        assertThat(defaultCastingError.getSheetName()).isNull();
        assertThat(defaultCastingError.getRow()).isEqualTo(1);
        assertThat(defaultCastingError.getColumn()).isEqualTo(1);
        assertThat(defaultCastingError.getException()).isSameAs(exception);
    }

    @Test
    void testConstructorAllNull() {
        DefaultCastingError defaultCastingError = new DefaultCastingError(null, null, null, 1, 1, null);
        assertThat(defaultCastingError.getValue()).isNull();
        assertThat(defaultCastingError.getDefaultValue()).isNull();
        assertThat(defaultCastingError.getSheetName()).isNull();
        assertThat(defaultCastingError.getRow()).isEqualTo(1);
        assertThat(defaultCastingError.getColumn()).isEqualTo(1);
        assertThat(defaultCastingError.getException()).isNull();
    }

    @Test
    void testConstructorException() {
        DefaultCastingError defaultCastingError = new DefaultCastingError("value", "default", "sheetName", 1, 1, new Exception());
        assertThat(defaultCastingError.getValue()).isEqualTo("value");
        assertThat(defaultCastingError.getDefaultValue()).isEqualTo("default");
        assertThat(defaultCastingError.getSheetName()).isEqualTo("sheetName");
        assertThat(defaultCastingError.getRow()).isEqualTo(1);
        assertThat(defaultCastingError.getColumn()).isEqualTo(1);
        assertThat(defaultCastingError.getException()).isInstanceOf(Exception.class);
    }
}
```