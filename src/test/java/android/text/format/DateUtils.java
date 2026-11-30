package android.text.format;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

// AI Declaration: This is a stub made with the help of gpt to allow us to test DataHelper
/**
 * @author Ali El-Khatib
 */
public final class DateUtils {

    public static boolean isToday(long timestamp) {
        ZoneId zone = ZoneId.systemDefault();

        return Instant.ofEpochMilli(timestamp)
                .atZone(zone)
                .toLocalDate()
                .equals(LocalDate.now(zone));
    }
}