package zeev.fraiman.moonphases.utils;

import java.util.Calendar;
import java.util.Locale;
import zeev.fraiman.moonphases.data.MoonPhaseDay;

public class MoonCalculator {

    // Known New Moon: 2000-01-06 18:14 UTC
    private static final long REF_NEW_MOON_MILLIS = 947182440000L;
    private static final double LUNAR_MONTH_DAYS = 29.530588853;
    private static final long DAY_IN_MILLIS = 24 * 60 * 60 * 1000L;

    public static MoonPhaseDay calculate(Calendar calendar) {
        // Use UTC for delta calculation to avoid timezone artifacts
        long currentMillis = calendar.getTimeInMillis();
        double diffDays = (double) (currentMillis - REF_NEW_MOON_MILLIS) / DAY_IN_MILLIS;
        
        double ageDays = diffDays % LUNAR_MONTH_DAYS;
        if (ageDays < 0) {
            ageDays += LUNAR_MONTH_DAYS;
        }

        // Illumination formula
        double illumination = (1 - Math.cos(2 * Math.PI * ageDays / LUNAR_MONTH_DAYS)) / 2;
        
        // Date formatting uses device locale for UI consistency
        String dateStr = String.format(Locale.US, "%04d-%02d-%02d", 
                calendar.get(Calendar.YEAR), 
                calendar.get(Calendar.MONTH) + 1, 
                calendar.get(Calendar.DAY_OF_MONTH));

        String phaseName = getPhaseName(ageDays);

        return new MoonPhaseDay(dateStr, phaseName, illumination * 100, ageDays);
    }

    private static String getPhaseName(double ageDays) {
        if (ageDays < 1.84566) return "Новолуние";
        if (ageDays < 5.53699) return "Молодая Луна";
        if (ageDays < 9.22831) return "Первая четверть";
        if (ageDays < 12.91963) return "Растущая Луна";
        if (ageDays < 16.61096) return "Полнолуние";
        if (ageDays < 20.30228) return "Убывающая Луна";
        if (ageDays < 23.99361) return "Последняя четверть";
        if (ageDays < 27.68493) return "Старая Луна";
        return "Новолуние";
    }
}
