public class StopWatch {

    static int DAILY_WORKING_HOURS = 24;
    int minutes ;

    public void Record(int minutes) {

        if(minutes<0) return;

        this.minutes+=minutes;
    }

    public int getMinutes() {
        return minutes % 60 ;
    }

    public int getHours() {
        int totalHours = this.minutes/60;
        return totalHours % DAILY_WORKING_HOURS;
    }
    public int getDays() {

        int totalHours = this.minutes/60;
        return totalHours / DAILY_WORKING_HOURS;
    }

}
