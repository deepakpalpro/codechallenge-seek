package org.dpk.app;

import org.dpk.app.processor.GetDailyTotalCarsProcessor;
import org.dpk.app.processor.GetTop3HalfHoursProcessor;
import org.dpk.app.processor.GetTotalCarsProcessor;
import org.dpk.app.processor.TrafficWindowProcessor;
import org.dpk.app.reader.TrafficRecordFileReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TrafficCounterApp {

    private static final Logger LOGGER = LoggerFactory.getLogger(TrafficCounterApp.class);

    public static void main(String[] args) {
        if(args.length==0){
            LOGGER.error("No file provided.");
            return;
        }


        try {
            var records= TrafficRecordFileReader.read(args[0]);

            System.out.println("Total cars: " + GetTotalCarsProcessor.process(records) );

            System.out.println("\nDaily Total cars: "  );
                    GetDailyTotalCarsProcessor.process(records).forEach((day,total)-> System.out.println(day+
                        " " +total
                    ));

            System.out.println("\nTop 3 half hours :");
            GetTop3HalfHoursProcessor.process(records).forEach( e-> System.out.println(e.dateTime()+" "+ e.count()));

            System.out.println("\n Lowest 3 hour period :");
            var result = TrafficWindowProcessor.findLowestWindow(records, 3);
            System.out.println("Total "+ result.total());

            result.window().forEach(e-> System.out.println(e.dateTime()+" "+ e.count()));

        } catch (Exception e) {
           LOGGER.error("Application Error", e);
        }

    }

    

}
