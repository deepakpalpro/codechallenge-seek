package org.dpk.app.processor;

import java.util.List;

import org.dpk.app.dto.TrafficRecord;

public class GetTotalCarsProcessor {
    public static int process(List<TrafficRecord> trafficRecords){
         return trafficRecords.stream().mapToInt(TrafficRecord::count).sum();
    }
}
