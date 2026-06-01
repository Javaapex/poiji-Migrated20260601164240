```java
package com.poiji.bind.mapping;

import com.poiji.exception.PoijiException;
import com.poiji.option.PoijiOptions;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.function.Consumer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SheetUnmarshallerTest {

    @Mock
    private Sheet sheet;

    @Mock
    private PoijiOptions options;

    @InjectMocks
    private SheetUnmarshaller unmarshaller;

    @BeforeEach
    public void setup() {
        when(sheet.getWorkbook()).thenReturn(new HSSFWorkbook());
    }

    @Test
    public void testUnmarshal_HSSFWorkbook() {
        // Arrange
        when(sheet.getWorkbook()).thenReturn(new HSSFWorkbook());

        // Act
        unmarshaller.unmarshal(String.class, (Consumer<String>) consumer -> {});

        // Assert
        assertThat(unmarshaller.baseFormulaEvaluator).isNotNull();
    }

    @Test
    public void testUnmarshal_XSSFWorkbook() {
        // Arrange
        when(sheet.getWorkbook()).thenReturn(new XSSFWorkbook());

        // Act
        unmarshaller.unmarshal(String.class, (Consumer<String>) consumer -> {});

        // Assert
        assertThat(unmarshaller.baseFormulaEvaluator).isNotNull();
    }

    @Test
    public void testUnmarshal_InvalidWorkbook() {
        // Arrange
        when(sheet.getWorkbook()).thenReturn(null);

        // Act and Assert
        assertThatThrownBy(() -> unmarshaller.unmarshal(String.class, (Consumer<String>) consumer -> {}))
                .isInstanceOf(PoijiException.class);
    }

    @Test
    public void testGetSheetName_Empty() {
        // Act and Assert
        assertThat(unmarshaller.getSheetName(String.class, options)).isEmpty();
    }

    @Test
    public void testWorkbook() {
        // Act and Assert
        assertThat(unmarshaller.workbook()).isNotNull();
    }
}
```