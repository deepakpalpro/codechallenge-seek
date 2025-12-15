package org.dpk.app.util;

import java.time.LocalDateTime;

public class DateTimeUtil {

    /* 
    LocalDateTime.parse is slow 
    1) uses regex
    2) create many objects
    3) zone and local check
    */
    //Custom parsing for better performing
    public static LocalDateTime qParse(String dateString){
        int year= Integer.parseInt(dateString.substring(0,4));
        int month=Integer.parseInt(dateString.substring(5,7));
        int day=Integer.parseInt(dateString.substring(8,10));
        int hour=Integer.parseInt(dateString.substring(11,13));
        int min=Integer.parseInt(dateString.substring(14,16));
        int sec=Integer.parseInt(dateString.substring(17,19));
        return LocalDateTime.of(year, month, day, hour, min,sec);
    }
}
