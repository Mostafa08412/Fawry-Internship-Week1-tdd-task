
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








}
