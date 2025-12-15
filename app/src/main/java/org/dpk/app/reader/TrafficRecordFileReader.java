package org.dpk.app.reader;


import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import org.dpk.app.dto.TrafficRecord;
import org.dpk.app.exception.TrafficFileException;
import org.dpk.app.util.DateTimeUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TrafficRecordFileReader {

    private static final Logger LOGGER = LoggerFactory.getLogger(TrafficRecordFileReader.class);

    public static List<TrafficRecord> read(String path){
        try(Stream<String> lines= Files.lines(Path.of(path))){
            return lines.filter(line-> !line.isBlank()).map(line->{
                try {
                    String[] dataFields=line.strip().split("\\s+");
                    return new TrafficRecord(DateTimeUtil.qParse(dataFields[0]),Integer.parseInt(dataFields[1] ));
                } catch (Exception e) {
                    LOGGER.error("Invalid Line Format: '{}' ", line, e);
                    throw new TrafficFileException("Invalid Line format",e);
                }
            }).toList();
        } catch(Exception e){
            LOGGER.error("Failed to read file '{}'", path, e);
            throw new TrafficFileException("Failed to read file", e);
        }
        
    }

    
}
