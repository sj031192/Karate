import com.intuit.karate.junit5.Karate;

public class TestLocal {

    @Karate.Test
    Karate testSample() {
        return Karate.run("classpath:features/sample.feature");
    }
}
