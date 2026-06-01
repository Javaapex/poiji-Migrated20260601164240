package com.poiji.bind.mapping;

import org.apache.poi.ss.util.CellAddress;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PoijiLogCellFormatTest {

    private PoijiLogCellFormat poijiLogCellFormat;

    @BeforeEach
    public void setUp() {
        poijiLogCellFormat = new PoijiLogCellFormat();
    }

    @Test
    public void testAddFormatWithValidParameters() {
        CellAddress cellAddress = new CellAddress("A1");
        short formatIndex = 10;
        String formatString = "yyyy-MM-dd";
        String cellType = "DATE";
        String cellStyleStr = "style1";

        poijiLogCellFormat.addFormat(cellAddress, formatIndex, formatString, cellType, cellStyleStr);

        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertEquals(1, formats.size());

        PoijiLogCellFormat.InternalCellFormat internalCellFormat = formats.get(0);
        assertEquals(cellAddress, internalCellFormat.getCellAddress());
        assertEquals(formatIndex, internalCellFormat.getFormatIndex());
        assertEquals(formatString, internalCellFormat.getFormatString());
        assertEquals(cellType, internalCellFormat.getCellType());
        assertEquals(cellStyleStr, internalCellFormat.getCellStypeStr());
    }

    @Test
    public void testAddFormatWithNullCellAddress() {
        short formatIndex = 5;
        String formatString = "format";
        String cellType = "STRING";
        String cellStyleStr = "style";

        poijiLogCellFormat.addFormat(null, formatIndex, formatString, cellType, cellStyleStr);

        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertEquals(1, formats.size());

        PoijiLogCellFormat.InternalCellFormat internalCellFormat = formats.get(0);
        assertNull(internalCellFormat.getCellAddress());
        assertEquals(formatIndex, internalCellFormat.getFormatIndex());
        assertEquals(formatString, internalCellFormat.getFormatString());
        assertEquals(cellType, internalCellFormat.getCellType());
        assertEquals(cellStyleStr, internalCellFormat.getCellStypeStr());
    }

    @Test
    public void testAddFormatWithEmptyStrings() {
        CellAddress cellAddress = new CellAddress("B2");
        short formatIndex = 0;
        String formatString = "";
        String cellType = "";
        String cellStyleStr = "";

        poijiLogCellFormat.addFormat(cellAddress, formatIndex, formatString, cellType, cellStyleStr);

        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertEquals(1, formats.size());

        PoijiLogCellFormat.InternalCellFormat internalCellFormat = formats.get(0);
        assertEquals(cellAddress, internalCellFormat.getCellAddress());
        assertEquals(formatIndex, internalCellFormat.getFormatIndex());
        assertEquals("", internalCellFormat.getFormatString());
        assertEquals("", internalCellFormat.getCellType());
        assertEquals("", internalCellFormat.getCellStypeStr());
    }

    @Test
    public void testFormatsReturnsUnmodifiableList() {
        CellAddress cellAddress = new CellAddress("C3");
        poijiLogCellFormat.addFormat(cellAddress, (short) 1, "format", "TYPE", "style");

        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertThrows(UnsupportedOperationException.class, () -> formats.add(new PoijiLogCellFormat.InternalCellFormat()));
    }

    @Test
    public void testMultipleAddFormats() {
        CellAddress addr1 = new CellAddress("A1");
        CellAddress addr2 = new CellAddress("B2");

        poijiLogCellFormat.addFormat(addr1, (short) 1, "format1", "DATE", "style1");
        poijiLogCellFormat.addFormat(addr2, (short) 2, "format2", "NUMBER", "style2");

        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertEquals(2, formats.size());

        assertEquals(addr1, formats.get(0).getCellAddress());
        assertEquals((short) 1, formats.get(0).getFormatIndex());
        assertEquals("format1", formats.get(0).getFormatString());
        assertEquals("DATE", formats.get(0).getCellType());
        assertEquals("style1", formats.get(0).getCellStypeStr());

        assertEquals(addr2, formats.get(1).getCellAddress());
        assertEquals((short) 2, formats.get(1).getFormatIndex());
        assertEquals("format2", formats.get(1).getFormatString());
        assertEquals("NUMBER", formats.get(1).getCellType());
        assertEquals("style2", formats.get(1).getCellStypeStr());
    }
}