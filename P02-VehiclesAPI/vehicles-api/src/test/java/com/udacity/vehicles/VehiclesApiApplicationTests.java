package com.udacity.vehicles;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "eureka.client.enabled=false",
        "pricing.endpoint=http://pricing-service"
})
public class VehiclesApiApplicationTests {

    @Test
    public void contextLoads() {
    }

}
