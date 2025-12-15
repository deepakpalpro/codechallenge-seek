package org.dpk.app.processor;

import java.util.List;

import org.dpk.app.dto.TrafficRecord;
import org.dpk.app.dto.WindowResultRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TrafficWindowProcessor{

    private static final Logger LOGGER = LoggerFactory.getLogger(TrafficWindowProcessor.class);

    
    
    public static WindowResultRecord findLowestWindow(List<TrafficRecord> records, int windowSize) {

        //
        if (records == null || records.size() < windowSize) {
            LOGGER.warn("Insufficent records to compute");
            return new WindowResultRecord(0, List.of());
        }

        //
        int minSum = 0;
        for (int i = 0; i < windowSize; i++) {
            minSum += records.get(i).count();
        }

        int minStartIndex = 0;

        for (int i = 1; i <= records.size() - windowSize; i++) {
            int currentSum = 0;
            for (int j = 0; j < windowSize; j++) {
                currentSum += records.get(i+j).count();
            }

            if (currentSum < minSum) {
                minSum = currentSum;
                minStartIndex = i;
            }
        }

        return new WindowResultRecord(minSum, records.subList(minStartIndex, minStartIndex + windowSize));
    }

}
