package com.poiji.bind.mapping;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.poiji.bind.mapping.SheetUnmarshaller;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class SheetUnmarshallerTest {

    @Mock
    private Sheet sheet;

    @Mock
    private PoijiOptions options;

    @InjectMocks
    private SheetUnmarshaller sheetUnmarshaller;

    @BeforeEach
    public void setup() {
        sheetUnmarshaller = new SheetUnmarshaller(sheet, options);
    }

    @Test
    public void testUnmarshal_HSSFWorkbook() {
        Workbook workbook = new HSSFWorkbook();
        doReturn(workbook).when(sheet).getWorkbook();
        Consumer<Object> consumer = mock(Consumer.class);
        sheetUnmarshaller.unmarshal(Object.class, consumer);
        verify(consumer).accept(any());
    }

    @Test
    public void testUnmarshal_XSSFWorkbook() {
        Workbook workbook = new XSSFWorkbook();
        doReturn(workbook).when(sheet).getWorkbook();
        Consumer<Object> consumer = mock(Consumer.class);
        sheetUnmarshaller.unmarshal(Object.class, consumer);
        verify(consumer).accept(any());
    }

    @Test
    public void testUnmarshal_InvalidWorkbook() {
        Workbook workbook = mock(Workbook.class);
        doReturn(workbook).when(sheet).getWorkbook();
        Consumer<Object> consumer = mock(Consumer.class);
        assertThrows(PoijiException.class, () -> sheetUnmarshaller.unmarshal(Object.class, consumer));
    }

    @Test
    public void testUnmarshal_NullSheet() {
        sheetUnmarshaller = new SheetUnmarshaller(null, options);
        Consumer<Object> consumer = mock(Consumer.class);
        assertThrows(NullPointerException.class, () -> sheetUnmarshaller.unmarshal(Object.class, consumer));
    }

    @Test
    public void testGetSheetName() {
        Optional<String> sheetName = sheetUnmarshaller.getSheetName(Object.class, options);
        assertTrue(sheetName.isEmpty());
    }

    @Test
    public void testWorkbook() {
        Workbook workbook = new HSSFWorkbook();
        doReturn(workbook).when(sheet).getWorkbook();
        assertEquals(workbook, sheetUnmarshaller.workbook());
    }

    @Test
    public void testUnmarshal_NullConsumer() {
        assertThrows(NullPointerException.class, () -> sheetUnmarshaller.unmarshal(Object.class, null));
    }

    @Test
    public void testUnmarshal_NullType() {
        Consumer<Object> consumer = mock(Consumer.class);
        assertThrows(NullPointerException.class, () -> sheetUnmarshaller.unmarshal(null, consumer));
    }
}