package org.dpk.app.processor;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.dpk.app.dto.TrafficRecord;

public class GetDailyTotalCarsProcessor {
        public static  Map<LocalDate, Integer>  process(List<TrafficRecord> trafficRecords){
        return trafficRecords.stream().collect(LinkedHashMap::new,
                (map, record) -> map.merge(record.dateTime().toLocalDate(), record.count(), Integer::sum),
                Map::putAll);
    }
}
