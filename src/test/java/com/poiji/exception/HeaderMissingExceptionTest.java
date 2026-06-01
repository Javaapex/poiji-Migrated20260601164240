```java
package com.poiji.exception;

import com.poiji.exception.HeaderMissingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class HeaderMissingExceptionTest {

    @Mock
    private Set<Integer> missingExcelCellHeadersMock;

    @Mock
    private Set<String> missingExcelCellNameHeadersMock;

    @InjectMocks
    private HeaderMissingException headerMissingException;

    @BeforeEach
    void setup() {
        when(missingExcelCellHeadersMock.size()).thenReturn(1);
        when(missingExcelCellNameHeadersMock.size()).thenReturn(1);
    }

    @Test
    void testConstructorWithValidInput() {
        String message = "Test message";
        headerMissingException = new HeaderMissingException(message, missingExcelCellHeadersMock, missingExcelCellNameHeadersMock);
        assertThat(headerMissingException.getMessage()).isEqualTo(message);
        assertThat(headerMissingException.getMissingExcelCellHeaders()).isEqualTo(missingExcelCellHeadersMock);
        assertThat(headerMissingException.getMissingExcelCellNameHeaders()).isEqualTo(missingExcelCellNameHeadersMock);
    }

    @Test
    void testConstructorWithNullMissingExcelCellHeaders() {
        String message = "Test message";
        headerMissingException = new HeaderMissingException(message, null, missingExcelCellNameHeadersMock);
        assertThat(headerMissingException.getMessage()).isEqualTo(message);
        assertThat(headerMissingException.getMissingExcelCellHeaders()).isEmpty();
        assertThat(headerMissingException.getMissingExcelCellNameHeaders()).isEqualTo(missingExcelCellNameHeadersMock);
    }

    @Test
    void testConstructorWithNullMissingExcelCellNameHeaders() {
        String message = "Test message";
        headerMissingException = new HeaderMissingException(message, missingExcelCellHeadersMock, null);
        assertThat(headerMissingException.getMessage()).isEqualTo(message);
        assertThat(headerMissingException.getMissingExcelCellHeaders()).isEqualTo(missingExcelCellHeadersMock);
        assertThat(headerMissingException.getMissingExcelCellNameHeaders()).isEmpty();
    }

    @Test
    void testGetMissingExcelCellHeaders() {
        headerMissingException = new HeaderMissingException("Test message", missingExcelCellHeadersMock, missingExcelCellNameHeadersMock);
        assertThat(headerMissingException.getMissingExcelCellHeaders()).isEqualTo(missingExcelCellHeadersMock);
    }

    @Test
    void testGetMissingExcelCellNameHeaders() {
        headerMissingException = new HeaderMissingException("Test message", missingExcelCellHeadersMock, missingExcelCellNameHeadersMock);
        assertThat(headerMissingException.getMissingExcelCellNameHeaders()).isEqualTo(missingExcelCellNameHeadersMock);
    }

    @Test
    void testGetMissingExcelCellHeadersWithEmptySet() {
        headerMissingException = new HeaderMissingException("Test message", Set.of(), missingExcelCellNameHeadersMock);
        assertThat(headerMissingException.getMissingExcelCellHeaders()).isEmpty();
    }

    @Test
    void testGetMissingExcelCellNameHeadersWithEmptySet() {
        headerMissingException = new HeaderMissingException("Test message", missingExcelCellHeadersMock, Set.of());
        assertThat(headerMissingException.getMissingExcelCellNameHeaders()).isEmpty();
    }

    @Test
    void testGetMissingExcelCellHeadersWithNull() {
        headerMissingException = new HeaderMissingException("Test message", null, missingExcelCellNameHeadersMock);
        assertThatThrownBy(headerMissingException::getMissingExcelCellHeaders).isInstanceOf(NullPointerException.class);
    }

    @Test
    void testGetMissingExcelCellNameHeadersWithNull() {
        headerMissingException = new HeaderMissingException("Test message", missingExcelCellHeadersMock, null);
        assertThatThrownBy(headerMissingException::getMissingExcelCellNameHeaders).isInstanceOf(NullPointerException.class);
    }
}
```