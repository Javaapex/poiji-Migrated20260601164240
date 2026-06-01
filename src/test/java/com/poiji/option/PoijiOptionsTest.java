```java
package com.poiji.option;

import com.poiji.config.Casting;
import com.poiji.config.DefaultCasting;
import com.poiji.config.DefaultFormatting;
import com.poiji.config.Formatting;
import com.poiji.exception.PoijiException;
import org.apache.poi.util.LocaleUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PoijiOptionsTest {

    @Mock
    private Casting casting;

    @Mock
    private Formatting formatting;

    @Mock
    private Locale locale;

    @InjectMocks
    private PoijiOptions poijiOptions;

    @BeforeEach
    public void setup() {
        poijiOptions = new PoijiOptions();
    }

    @Test
    public void testGetLimit() {
        poijiOptions.setLimit(10);
        assertThat(poijiOptions.getLimit()).isEqualTo(10);
    }

    @Test
    public void testSetLimit() {
        poijiOptions.setLimit(10);
        assertThat(poijiOptions.getLimit()).isEqualTo(10);
    }

    @Test
    public void testGetSkip() {
        poijiOptions.setSkip(5);
        assertThat(poijiOptions.skip()).isEqualTo(5);
    }

    @Test
    public void testSetSkip() {
        poijiOptions.setSkip(5);
        assertThat(poijiOptions.skip()).isEqualTo(5);
    }

    @Test
    public void testGetSheetIndex() {
        poijiOptions.setSheetIndex(1);
        assertThat(poijiOptions.sheetIndex()).isEqualTo(1);
    }

    @Test
    public void testSetSheetIndex() {
        poijiOptions.setSheetIndex(1);
        assertThat(poijiOptions.sheetIndex()).isEqualTo(1);
    }

    @Test
    public void testGetPassword() {
        poijiOptions.setPassword("password");
        assertThat(poijiOptions.getPassword()).isEqualTo("password");
    }

    @Test
    public void testSetPassword() {
        poijiOptions.setPassword("password");
        assertThat(poijiOptions.getPassword()).isEqualTo("password");
    }

    @Test
    public void testGetDatePattern() {
        poijiOptions.setDatePattern("yyyy-MM-dd");
        assertThat(poijiOptions.datePattern()).isEqualTo("yyyy-MM-dd");
    }

    @Test
    public void testSetDatePattern() {
        poijiOptions.setDatePattern("yyyy-MM-dd");
        assertThat(poijiOptions.datePattern()).isEqualTo("yyyy-MM-dd");
    }

    @Test
    public void testGetDateFormatter() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        poijiOptions.setDateFormatter(formatter);
        assertThat(poijiOptions.dateFormatter()).isEqualTo(formatter);
    }

    @Test
    public void testSetDateFormatter() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        poijiOptions.setDateFormatter(formatter);
        assertThat(poijiOptions.dateFormatter()).isEqualTo(formatter);
    }

    @Test
    public void testGetTimeFormatter() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        poijiOptions.setTimeFormatter(formatter);
        assertThat(poijiOptions.timeFormatter()).isEqualTo(formatter);
    }

    @Test
    public void testSetTimeFormatter() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        poijiOptions.setTimeFormatter(formatter);
        assertThat(poijiOptions.timeFormatter()).isEqualTo(formatter);
    }

    @Test
    public void testGetDateTimeFormatter() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        poijiOptions.setDateTimeFormatter(formatter);
        assertThat(poijiOptions.dateTimeFormatter()).isEqualTo(formatter);
    }

    @Test
    public void testSetDateTimeFormatter() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        poijiOptions.setDateTimeFormatter(formatter);
        assertThat(poijiOptions.dateTimeFormatter()).isEqualTo(formatter);
    }

    @Test
    public void testGetPreferNullOverDefault() {
        poijiOptions.setPreferNullOverDefault(true);
        assertThat(poijiOptions.preferNullOverDefault()).isTrue();
    }

    @Test
    public void testSetPreferNullOverDefault() {
        poijiOptions.setPreferNullOverDefault(true);
        assertThat(poijiOptions.preferNullOverDefault()).isTrue();
    }

    @Test
    public void testGetCasting() {
        poijiOptions.setCasting(casting);
        assertThat(poijiOptions.getCasting()).isEqualTo(casting);
    }

    @Test
    public void testSetCasting() {
        poijiOptions.setCasting(casting);
        assertThat(poijiOptions.getCasting()).isEqualTo(casting);
    }

    @Test
    public void testGetFormatting() {
        poijiOptions.setFormatting(formatting);
        assertThat(poijiOptions.getFormatting()).isEqualTo(formatting);
    }

    @Test
    public void testSetFormatting() {
        poijiOptions.setFormatting(formatting);
        assertThat(poijiOptions.getFormatting()).isEqualTo(formatting);
    }

    @Test
    public void testGetLocale() {
        poijiOptions.setLocale(locale);
        assertThat(poijiOptions.getLocale()).isEqualTo(locale);
    }

    @Test
    public void testSetLocale() {
        poijiOptions.setLocale(locale);
        assertThat(poijiOptions.getLocale()).isEqualTo(locale);
    }

    @Test
    public void testGetRawData() {
        poijiOptions.setRawData(true);
        assertThat(poijiOptions.getRawData()).isTrue();
    }

    @Test
    public void testSetRawData() {
        poijiOptions.setRawData(true);
        assertThat(poijiOptions.getRawData()).isTrue();
    }

    @Test
    public void testGetIgnoreFileExtension() {
        poijiOptions.setIgnoreFileExtension(true);
        assertThat(poijiOptions.getIgnoreFileExtension()).isTrue();
    }

    @Test
    public void testSetIgnoreFileExtension() {
        poijiOptions.setIgnoreFileExtension(true);
        assertThat(poijiOptions.getIgnoreFileExtension()).isTrue();
    }

    @Test
    public void testGetProcessEmptyCell() {
        poijiOptions.setProcessEmptyCell(true);
        assertThat(poijiOptions.getProcessEmptyCell()).isTrue();
    }

    @Test
    public void testSetProcessEmptyCell() {
        poijiOptions.setProcessEmptyCell(true);
        assertThat(poijiOptions.getProcessEmptyCell()).isTrue();
    }

    @Test
    public void testGetPoijiNumberFormat() {
        poijiOptions.setPoijiNumberFormat(new PoijiNumberFormat());
        assertThat(poijiOptions.getPoijiNumberFormat()).isNotNull();
    }

    @Test
    public void testSetPoijiNumberFormat() {
        poijiOptions.setPoijiNumberFormat(new PoijiNumberFormat());
        assertThat(poijiOptions.getPoijiNumberFormat()).isNotNull();
    }

    @Test
    public void testGetPo