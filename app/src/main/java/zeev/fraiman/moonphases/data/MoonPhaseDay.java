package zeev.fraiman.moonphases.data;

public class MoonPhaseDay {
    private int id;
    private String date; // YYYY-MM-DD
    private String phaseName;
    private double illuminationPercent;
    private double moonAgeDays;
    private String moonriseTime;
    private String moonsetTime;
    private boolean isFavorite;

    public MoonPhaseDay() {}

    public MoonPhaseDay(String date, String phaseName, double illuminationPercent, double moonAgeDays) {
        this.date = date;
        this.phaseName = phaseName;
        this.illuminationPercent = illuminationPercent;
        this.moonAgeDays = moonAgeDays;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getPhaseName() { return phaseName; }
    public void setPhaseName(String phaseName) { this.phaseName = phaseName; }

    public double getIlluminationPercent() { return illuminationPercent; }
    public void setIlluminationPercent(double illuminationPercent) { this.illuminationPercent = illuminationPercent; }

    public double getMoonAgeDays() { return moonAgeDays; }
    public void setMoonAgeDays(double moonAgeDays) { this.moonAgeDays = moonAgeDays; }

    public String getMoonriseTime() { return moonriseTime; }
    public void setMoonriseTime(String moonriseTime) { this.moonriseTime = moonriseTime; }

    public String getMoonsetTime() { return moonsetTime; }
    public void setMoonsetTime(String moonsetTime) { this.moonsetTime = moonsetTime; }

    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}
