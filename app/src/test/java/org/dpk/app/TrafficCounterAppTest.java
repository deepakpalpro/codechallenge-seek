package org.dpk.app;

import static org.junit.Assert.assertEquals;

import java.time.LocalDate;
import java.util.List;

import org.dpk.app.dto.TrafficRecord;
import org.dpk.app.processor.GetDailyTotalCarsProcessor;
import org.dpk.app.processor.GetTop3HalfHoursProcessor;
import org.dpk.app.processor.GetTotalCarsProcessor;
import org.dpk.app.processor.TrafficWindowProcessor;
import org.dpk.app.util.DateTimeUtil;
import org.junit.Test;

public class TrafficCounterAppTest {

    private TrafficRecord make(String dateString, int count) {
        return new TrafficRecord(DateTimeUtil.qParse(dateString), count);
    }

    @Test
    public void testGetTotalCars() {
        var records = List.of(
                make("2025-01-01T00:00:00", 10),
                make("2025-01-01T00:30:00", 10));
        assertEquals(20, GetTotalCarsProcessor.process(records));
    }

    @Test
    public void testGetDailyTotalCars() {
        var records = List.of(
                make("2025-01-01T00:00:00", 10),
                make("2025-01-01T00:30:00", 10),
                make("2025-01-02T00:00:00", 10));

        var dailyTotals = GetDailyTotalCarsProcessor.process(records);
        assertEquals(Integer.valueOf(20), dailyTotals.get(LocalDate.of(2025, 1, 1)));
        assertEquals(Integer.valueOf(10), dailyTotals.get(LocalDate.of(2025, 1, 2)));

    }

    @Test
    public void testGetTop3HalfHours() {
        var records = List.of(
                make("2025-01-01T00:00:00", 10),
                make("2025-01-01T00:30:00", 30),
                make("2025-01-01T01:00:00", 40),
                make("2025-01-01T01:30:00", 20),
                make("2025-01-01T02:00:00", 5));
        var top3HalfHours = GetTop3HalfHoursProcessor.process(records);
        assertEquals(List.of(40, 30, 20), top3HalfHours.stream().map(TrafficRecord::count).toList());
    }


    @Test
    public void testGetLowest3HalfHoursWindow() {
        var records = List.of(
                make("2025-01-01T00:00:00", 10),
                make("2025-01-01T00:30:00", 30),
                make("2025-01-01T01:00:00", 40),
                make("2025-01-01T01:30:00", 20),
                make("2025-01-01T02:00:00", 5));
        var windowResult = TrafficWindowProcessor.findLowestWindow(records, 3);
        assertEquals(65, windowResult.total());
        assertEquals(DateTimeUtil.qParse("2025-01-01T01:00:00"), windowResult.window().get(0).dateTime());

    }

}
