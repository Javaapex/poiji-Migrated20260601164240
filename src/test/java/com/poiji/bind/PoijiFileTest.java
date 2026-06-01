package com.poiji.bind;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class PoijiFileTest {

    @Mock
    private File mockFile;

    private PoijiFile<File> poijiFile;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        poijiFile = new PoijiFile<>(mockFile);
    }

    @Test
    void testFileReturnsCorrectInstance() {
        File result = poijiFile.file();
        assertEquals(mockFile, result);
    }

    @Test
    void testFileReturnsSameInstanceOnMultipleCalls() {
        File firstCall = poijiFile.file();
        File secondCall = poijiFile.file();
        assertSame(firstCall, secondCall);
    }

    @Test
    void testConstructorStoresReferenceCorrectly() {
        assertNotNull(poijiFile.file());
        assertEquals(mockFile, poijiFile.file());
    }
}