```java
package com.poiji.bind;

import com.poiji.bind.PoijiInputStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.InputStream;
import java.io.ByteArrayInputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PoijiInputStreamTest {

    @Mock
    private InputStream inputStream;

    @InjectMocks
    private PoijiInputStream<InputStream> poijiInputStream;

    @BeforeEach
    public void setup() {
        poijiInputStream = new PoijiInputStream<>(inputStream);
    }

    @Test
    public void testStream_ReturnsInputStream() {
        // Given
        when(inputStream instanceof ByteArrayInputStream).thenReturn(true);

        // When
        InputStream result = poijiInputStream.stream();

        // Then
        assertEquals(inputStream, result);
    }

    @Test
    public void testStream_ReturnsNullInputStream() {
        // Given
        when(inputStream instanceof ByteArrayInputStream).thenReturn(false);

        // When
        InputStream result = poijiInputStream.stream();

        // Then
        assertEquals(inputStream, result);
    }

    @Test
    public void testStream_ThrowsNullPointerException() {
        // Given
        when(inputStream).thenThrow(NullPointerException.class);

        // When
        NullPointerException exception = assertThrows(NullPointerException.class, poijiInputStream::stream);

        // Then
        assertEquals(NullPointerException.class, exception.getClass());
    }
}
```