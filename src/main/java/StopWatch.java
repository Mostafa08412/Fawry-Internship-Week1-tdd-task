public class StopWatch {

    static int DAILY_WORKING_HOURS = 8;
    int minutes ;

    public void Record(int minutes) {

        if(minutes<0) return;

        this.minutes+=minutes;
    }

    public int getMinutes() {
        return minutes;
    }

    public int getHours() {
        return 0;
    }
    public int getDays() {
        return 0;
    }

}
