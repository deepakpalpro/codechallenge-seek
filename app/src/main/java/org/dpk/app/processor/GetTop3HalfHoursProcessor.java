package org.dpk.app.processor;

import java.util.Comparator;
import java.util.List;

import org.dpk.app.dto.TrafficRecord;

public class GetTop3HalfHoursProcessor {
    public static List<TrafficRecord> process(List<TrafficRecord>  trafficRecords){
        return trafficRecords.stream().sorted(Comparator.comparing(TrafficRecord::count).reversed()).limit(3).toList();
    }
}
