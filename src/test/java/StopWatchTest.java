
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

public class StopWatchTest {


    StopWatch stopWatch;



    @Test
    void GivenValidMinutesInputWhenRecordThenMinutesIncremented(){

        stopWatch = new StopWatch();


        stopWatch.Record(10);


        Assertions.assertThat(stopWatch.getMinutes()).isEqualTo(10);

    }

    @Test
    void GivenNegativeMinutesInputWhenRecordThenMinutesNotAffected(){

        stopWatch = new StopWatch();


        stopWatch.Record(10);

        stopWatch.Record(-10);


        Assertions.assertThat(stopWatch.getMinutes()).isEqualTo(10);

    }

    @Test
    void Given60MinutesWhenRecordThenHoursIncrementedByOne(){

        stopWatch = new StopWatch();


        stopWatch.Record(60);


        Assertions.assertThat(stopWatch.getMinutes()).isEqualTo(0);
        Assertions.assertThat(stopWatch.getHours()).isEqualTo(1);

    }


    @Test
    void Given1440MinutesWhenRecordThenDaysIncrementedByOne(){
        // 1440 minutes = 24 hours = 1 Working Day
        stopWatch = new StopWatch();

        stopWatch.Record(1440);

        Assertions.assertThat(stopWatch.getDays()).isEqualTo(1);
        Assertions.assertThat(stopWatch.getHours()).isEqualTo(0);
        Assertions.assertThat(stopWatch.getMinutes()).isEqualTo(0);
    }

    @Test
    void GivenComplexInputWhenRecordThenReturnCorrectDaysHoursMinutes() {

        stopWatch = new StopWatch();
        // 1500 minutes = 25 hours = 1 Day, 1 Hor, 0 Minutes
        stopWatch.Record(1500);
        Assertions.assertThat(stopWatch.getDays()).isEqualTo(1);
        Assertions.assertThat(stopWatch.getHours()).isEqualTo(1);
        Assertions.assertThat(stopWatch.getMinutes()).isEqualTo(0);
    }





}
