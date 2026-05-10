package com.example;

import com.intuit.karate.Results;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RunnerClass {

    @Test
    void testSample() {
        Results results = com.intuit.karate.Runner.path("classpath:features/sample.feature").parallel(0);
        assertEquals(0, results.getFailCount(), results.getErrorMessages());
    }
}
