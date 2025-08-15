public class TimeConverterManager {
    private int totalSeconds;

    public void setTotalSeconds(int totalSeconds) {
        this.totalSeconds = totalSeconds;
    }

    public int getHours() {
        return totalSeconds / 3600;
    }

    public int getMinutes() {
        return (totalSeconds % 3600) / 60;
    }

    public int getRemainingSeconds() {
        return totalSeconds % 60;
    }

    public String getFormattedTimeConversion() {
        int hours = getHours();
        int minutes = getMinutes();
        int remainingSeconds = getRemainingSeconds();

        return hours + " Hours " + minutes + " Minutes " + remainingSeconds + " Seconds";
    }
}