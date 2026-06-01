package com.poiji.bind.mapping;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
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
    void testFormatRawCellContents_RawDataEnabled() {
        when(options.isRawData()).thenReturn(true);
        String result = poijiDataFormatter.formatRawCellContents(123.45, 0, "General", false);
        assertEquals(NumberToTextConverter.toText(123.45), result);
    }

    @Test
    void testFormatRawCellContents_RawDataDisabled() {
        when(options.isRawData()).thenReturn(false);
        String result = poijiDataFormatter.formatRawCellContents(123.45, 0, "General", false);
        assertEquals(DataFormatter.getInstance().formatRawCellContents(123.45, 0, "General", false), result);
    }

    @Test
    void testFormatRawCellContents_DateFormat() {
        when(options.isRawData()).thenReturn(true);
        when(DateUtil.isADateFormat(anyInt(), anyString())).thenReturn(true);
        String result = poijiDataFormatter.formatRawCellContents(123.45, 0, "General", false);
        assertEquals(DataFormatter.getInstance().formatRawCellContents(123.45, 0, "General", false), result);
    }

    @Test
    void testFormatRawCellContents_NullOptions() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(null);
        assertThrows(NullPointerException.class, () -> formatter.formatRawCellContents(123.45, 0, "General", false));
    }

    @Test
    void testFormatRawCellContents_NullFormatString() {
        String result = poijiDataFormatter.formatRawCellContents(123.45, 0, null, false);
        assertEquals(DataFormatter.getInstance().formatRawCellContents(123.45, 0, null, false), result);
    }

    @Test
    void testFormatRawCellContents_EmptyFormatString() {
        String result = poijiDataFormatter.formatRawCellContents(123.45, 0, "", false);
        assertEquals(DataFormatter.getInstance().formatRawCellContents(123.45, 0, "", false), result);
    }

    @Test
    void testFormatRawCellContents_BoundaryValue() {
        when(options.isRawData()).thenReturn(true);
        String result = poijiDataFormatter.formatRawCellContents(Double.MAX_VALUE, 0, "General", false);
        assertEquals(NumberToTextConverter.toText(Double.MAX_VALUE), result);
    }

    @Test
    void testFormatRawCellContents_Exception() {
        when(options.isRawData()).thenReturn(true);
        assertThrows(NumberFormatException.class, () -> poijiDataFormatter.formatRawCellContents(Double.NaN, 0, "General", false));
    }
}