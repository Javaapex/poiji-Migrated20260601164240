```java
package com.poiji.config;

import com.poiji.option.PoijiOptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DefaultFormattingTest {

    @Mock
    private PoijiOptions poijiOptions;

    @InjectMocks
    private DefaultFormatting defaultFormatting;

    @BeforeEach
    void setup() {
        when(poijiOptions.getCaseInsensitive()).thenReturn(true);
        when(poijiOptions.getIgnoreWhitespaces()).thenReturn(true);
    }

    @Test
    void testTransform_CaseInsensitive() {
        String value = "Hello World";
        String result = defaultFormatting.transform(poijiOptions, value);
        assertThat(result).isEqualTo("hello world");
    }

    @Test
    void testTransform_IgnoreWhitespaces() {
        String value = "   Hello World   ";
        String result = defaultFormatting.transform(poijiOptions, value);
        assertThat(result).isEqualTo("hello world");
    }

    @Test
    void testTransform_NoCaseInsensitive() {
        when(poijiOptions.getCaseInsensitive()).thenReturn(false);
        String value = "Hello World";
        String result = defaultFormatting.transform(poijiOptions, value);
        assertThat(result).isEqualTo("Hello World");
    }

    @Test
    void testTransform_NoIgnoreWhitespaces() {
        when(poijiOptions.getIgnoreWhitespaces()).thenReturn(false);
        String value = "   Hello World   ";
        String result = defaultFormatting.transform(poijiOptions, value);
        assertThat(result).isEqualTo("   Hello World   ");
    }

    @Test
    void testTransform_NullValue() {
        String value = null;
        assertThrows(NullPointerException.class, () -> defaultFormatting.transform(poijiOptions, value));
    }

    @Test
    void testTransform_NullOptions() {
        PoijiOptions options = null;
        assertThrows(NullPointerException.class, () -> defaultFormatting.transform(options, "Hello World"));
    }
}
```