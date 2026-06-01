package com.poiji.bind.mapping;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.apache.poi.ss.util.CellAddress;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PoijiLogCellFormatTest {

    private PoijiLogCellFormat poijiLogCellFormat;

    @BeforeEach
    void setup() {
        poijiLogCellFormat = new PoijiLogCellFormat();
    }

    @Test
    void testFormats() {
        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertTrue(formats instanceof ArrayList);
        assertTrue(formats.isEmpty());
    }

    @Test
    void testAddFormat() {
        CellAddress cellAddress = new CellAddress(1, 1);
        poijiLogCellFormat.addFormat(cellAddress, (short) 1, "formatString", "cellType", "cellStyleStr");
        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertEquals(1, formats.size());
        PoijiLogCellFormat.InternalCellFormat internalCellFormat = formats.get(0);
        assertEquals(cellAddress, internalCellFormat.getCellAddress());
        assertEquals((short) 1, internalCellFormat.getFormatIndex());
        assertEquals("formatString", internalCellFormat.getFormatString());
        assertEquals("cellType", internalCellFormat.getCellType());
        assertEquals("cellStyleStr", internalCellFormat.getCellStypeStr());
    }

    @Test
    void testAddFormatNullCellAddress() {
        assertThrows(NullPointerException.class, () -> poijiLogCellFormat.addFormat(null, (short) 1, "formatString", "cellType", "cellStyleStr"));
    }

    @Test
    void testAddFormatNullFormatString() {
        CellAddress cellAddress = new CellAddress(1, 1);
        poijiLogCellFormat.addFormat(cellAddress, (short) 1, null, "cellType", "cellStyleStr");
        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertEquals(1, formats.size());
        PoijiLogCellFormat.InternalCellFormat internalCellFormat = formats.get(0);
        assertEquals(cellAddress, internalCellFormat.getCellAddress());
        assertEquals((short) 1, internalCellFormat.getFormatIndex());
        assertEquals(null, internalCellFormat.getFormatString());
        assertEquals("cellType", internalCellFormat.getCellType());
        assertEquals("cellStyleStr", internalCellFormat.getCellStypeStr());
    }

    @Test
    void testAddFormatNullCellType() {
        CellAddress cellAddress = new CellAddress(1, 1);
        poijiLogCellFormat.addFormat(cellAddress, (short) 1, "formatString", null, "cellStyleStr");
        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertEquals(1, formats.size());
        PoijiLogCellFormat.InternalCellFormat internalCellFormat = formats.get(0);
        assertEquals(cellAddress, internalCellFormat.getCellAddress());
        assertEquals((short) 1, internalCellFormat.getFormatIndex());
        assertEquals("formatString", internalCellFormat.getFormatString());
        assertEquals(null, internalCellFormat.getCellType());
        assertEquals("cellStyleStr", internalCellFormat.getCellStypeStr());
    }

    @Test
    void testAddFormatNullCellStyleStr() {
        CellAddress cellAddress = new CellAddress(1, 1);
        poijiLogCellFormat.addFormat(cellAddress, (short) 1, "formatString", "cellType", null);
        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertEquals(1, formats.size());
        PoijiLogCellFormat.InternalCellFormat internalCellFormat = formats.get(0);
        assertEquals(cellAddress, internalCellFormat.getCellAddress());
        assertEquals((short) 1, internalCellFormat.getFormatIndex());
        assertEquals("formatString", internalCellFormat.getFormatString());
        assertEquals("cellType", internalCellFormat.getCellType());
        assertEquals(null, internalCellFormat.getCellStypeStr());
    }

    @Test
    void testInternalCellFormatToString() {
        PoijiLogCellFormat.InternalCellFormat internalCellFormat = new PoijiLogCellFormat.InternalCellFormat();
        internalCellFormat.setCellAddress(new CellAddress(1, 1));
        internalCellFormat.setCellStypeStr("cellStyleStr");
        internalCellFormat.setFormatIndex((short) 1);
        internalCellFormat.setFormatString("formatString");
        internalCellFormat.setCellType("cellType");
        String toString = internalCellFormat.toString();
        assertTrue(toString.contains("cellType='cellType'"));
        assertTrue(toString.contains("formatIndex=1"));
        assertTrue(toString.contains("formatString='formatString'"));
        assertTrue(toString.contains("cellStypeStr='cellStyleStr'"));
        assertTrue(toString.contains("cellAddress="));
    }
}