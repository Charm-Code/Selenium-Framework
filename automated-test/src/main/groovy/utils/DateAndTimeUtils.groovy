package utils

import java.text.SimpleDateFormat
@SuppressWarnings("unused")
class DateAndTimeUtils {

    static def getTimeMillis(){
        def timestamp = System.currentTimeMillis()
        return timestamp
    }

    static def getDateTime(String pattern){
        Date date = new Date()
        SimpleDateFormat formater = new SimpleDateFormat(pattern)
        return formater.format(date).toString()
    }


}
