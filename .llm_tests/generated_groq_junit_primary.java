```java
package com.poiji.util;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.poiji.annotation.ExcelCellRange;
import com.poiji.exception.IllegalCastException;
import com.poiji.exception.PoijiInstantiationException;
import org.apache.commons.collections4.MultiValuedMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static org.apache.commons.collections4.MultiValuedMap.DEFAULT_MULTI_VALUED_MAP_FACTORY;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ReflectUtilTest {

    @Mock
    private Class<?> typeMock;

    @Mock
    private Class<?> recordComponentClassMock;

    @Mock
    private Method getNameMethodMock;

    @Mock
    private Method getTypeMethodMock;

    @Mock
    private Field fieldMock;

    @Mock
    private Annotation excelCellRangeMock;

    @Mock
    private Annotation annotationMock;

    @Mock
    private Constructor<?> constructorMock;

    @Mock
    private Object[] componentsMock;

    @Mock
    private Object[] argsMock;

    @Mock
    private MultiValuedMap<String, Object> multiValuedMapMock;

    private ReflectUtil reflectUtil;

    @BeforeEach
    public void setup() {
        reflectUtil = new ReflectUtil();
    }

    @Test
    public void testNewInstanceOf() {
        when(typeMock.getDeclaredConstructor()).thenReturn(constructorMock);
        when(constructorMock.newInstance()).thenReturn("instance");
        assertEquals("instance", reflectUtil.newInstanceOf(typeMock));
    }

    @Test
    public void testNewInstanceOfThrowsPoijiInstantiationException() {
        when(typeMock.getDeclaredConstructor()).thenThrow(new NoSuchMethodException());
        assertThrows(PoijiInstantiationException.class, () -> reflectUtil.newInstanceOf(typeMock));
    }

    @Test
    public void testNewRecordInstance() {
        when(typeMock.getDeclaredConstructor(componentsMock)).thenReturn(constructorMock);
        when(constructorMock.newInstance(argsMock)).thenReturn("recordInstance");
        when(recordComponentClassMock.getMethod("getName")).thenReturn(getNameMethodMock);
        when(recordComponentClassMock.getMethod("getType")).thenReturn(getTypeMethodMock);
        when(getNameMethodMock.invoke(componentsMock[0])).thenReturn("componentName");
        when(getTypeMethodMock.invoke(componentsMock[0])).thenReturn(String.class);
        when(typeMock.getDeclaredConstructor(String.class)).thenReturn(constructorMock);
        when(constructorMock.newInstance("componentValue")).thenReturn("recordInstance");
        assertEquals("recordInstance", reflectUtil.newRecordInstance(typeMock, Map.of("componentName", "componentValue")));
    }

    @Test
    public void testNewRecordInstanceThrowsPoijiInstantiationException() {
        when(typeMock.getDeclaredConstructor(componentsMock)).thenThrow(new NoSuchMethodException());
        assertThrows(PoijiInstantiationException.class, () -> reflectUtil.newRecordInstance(typeMock, Map.of()));
    }

    @Test
    public void testIsRecord() {
        when(Class.class.getMethod("isRecord")).thenReturn(MethodMock);
        when(MethodMock.invoke(typeMock)).thenReturn(true);
        assertEquals(true, reflectUtil.isRecord(typeMock));
    }

    @Test
    public void testIsRecordReturnsFalse() {
        when(Class.class.getMethod("isRecord")).thenReturn(MethodMock);
        when(MethodMock.invoke(typeMock)).thenReturn(false);
        assertEquals(false, reflectUtil.isRecord(typeMock));
    }

    @Test
    public void testFindRecursivePoijiAnnotations() {
        when(typeMock.getDeclaredFields()).thenReturn(List.of(fieldMock));
        when(fieldMock.getAnnotation(ExcelCellRange.class)).thenReturn(excelCellRangeMock);
        when(fieldMock.getType()).thenReturn(typeMock);
        when(reflectUtil.findRecursivePoijiAnnotations(typeMock, ExcelCellRange.class)).thenReturn(List.of(excelCellRangeMock));
        assertEquals(List.of(excelCellRangeMock), reflectUtil.findRecursivePoijiAnnotations(typeMock, ExcelCellRange.class));
    }

    @Test
    public void testSetFieldData() {
        when(fieldMock.setAccessible(true)).thenReturn(true);
        when(fieldMock.set(instanceMock, "value")).thenReturn(true);
        reflectUtil.setFieldData(fieldMock, "value", instanceMock);
    }

    @Test
    public void testPutFieldMultiValueMapData() {
        when(fieldMock.setAccessible(true)).thenReturn(true);
        when(fieldMock.get(instanceMock)).thenReturn(multiValuedMapMock);
        when(multiValuedMapMock.put("columnName", "value")).thenReturn(true);
        reflectUtil.putFieldMultiValueMapData(fieldMock, "columnName", "value", instanceMock);
    }

    private static class MethodMock implements Method {
        @Override
        public Object invoke(Object o, Object... objects) throws Throwable {
            return null;
        }
    }

    private static class InstanceMock {
    }
}
```