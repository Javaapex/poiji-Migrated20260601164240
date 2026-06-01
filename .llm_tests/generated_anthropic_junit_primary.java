```java
package com.poiji.bind.mapping;

import com.poiji.option.PoijiOptions;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.util.NumberToTextConverter;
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
public class PoijiDataFormatterTest {

    @Mock
    private PoijiOptions options;

    @InjectMocks
    private PoijiDataFormatter poijiDataFormatter;

    @BeforeEach
    void setup() {
        poijiDataFormatter = new PoijiDataFormatter(options);
    }

    @Test
    void testFormatRawCellContents_RawDataEnabled_ReturnsTextRepresentation() {
        // Arrange
        when(options.isRawData()).thenReturn(true);

        // Act
        String result = poijiDataFormatter.formatRawCellContents(123.45, 0, "yyyy-MM-dd", false);

        // Assert
        assertThat(result).isEqualTo("123.45");
    }

    @Test
    void testFormatRawCellContents_RawDataDisabled_ReturnsDefaultRepresentation() {
        // Arrange
        when(options.isRawData()).thenReturn(false);

        // Act
        String result = poijiDataFormatter.formatRawCellContents(123.45, 0, "yyyy-MM-dd", false);

        // Assert
        assertThat(result).isEqualTo(NumberToTextConverter.toText(123.45));
    }

    @Test
    void testFormatRawCellContents_DateFormat_ReturnsDefaultRepresentation() {
        // Arrange
        when(options.isRawData()).thenReturn(false);

        // Act
        String result = poijiDataFormatter.formatRawCellContents(123.45, 0, "yyyy-MM-dd", false);

        // Assert
        assertThat(result).isEqualTo(NumberToTextConverter.toText(123.45));
    }

    @Test
    void testFormatRawCellContents_NullValue_ThrowsNullPointerException() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> poijiDataFormatter.formatRawCellContents(null, 0, "yyyy-MM-dd", false));
    }

    @Test
    void testFormatRawCellContents_EmptyFormatString_ThrowsNullPointerException() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> poijiDataFormatter.formatRawCellContents(123.45, 0, "", false));
    }
}
```