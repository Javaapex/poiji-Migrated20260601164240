```java
package com.poiji.parser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BooleanParserTest {

    @Mock
    private String value;

    @InjectMocks
    private BooleanParser parser;

    @BeforeEach
    void setup() {
        when(value.trim()).thenReturn("true", "false", "1", "0", "invalid");
    }

    @Test
    void testParseTrue() {
        when(value.trim()).thenReturn("true");
        Boolean result = parser.parse(value);
        assertThat(result).isTrue();
    }

    @Test
    void testParseFalse() {
        when(value.trim()).thenReturn("false");
        Boolean result = parser.parse(value);
        assertThat(result).isFalse();
    }

    @Test
    void testParseLibreOfficeTrue() {
        when(value.trim()).thenReturn("1");
        Boolean result = parser.parse(value);
        assertThat(result).isTrue();
    }

    @Test
    void testParseLibreOfficeFalse() {
        when(value.trim()).thenReturn("0");
        Boolean result = parser.parse(value);
        assertThat(result).isFalse();
    }

    @Test
    void testParseInvalidValue() {
        when(value.trim()).thenReturn("invalid");
        assertThatThrownBy(() -> parser.parse(value)).isInstanceOf(BooleanParseException.class);
    }

    @Test
    void testParseNullValue() {
        when(value.trim()).thenReturn(null);
        assertThatThrownBy(() -> parser.parse(value)).isInstanceOf(BooleanParseException.class);
    }
}
```