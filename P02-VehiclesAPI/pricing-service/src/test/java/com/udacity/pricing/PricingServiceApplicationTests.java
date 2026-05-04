package com.udacity.pricing;

import static org.assertj.core.api.Assertions.assertThat;

import com.udacity.pricing.domain.price.Price;
import com.udacity.pricing.domain.price.PriceRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"eureka.client.enabled=false"
})
public class PricingServiceApplicationTests {

	@Autowired
	private PriceRepository repository;

	@Test
	public void contextLoads() {
	}

	@Test
	public void repositoryProvidesSeededPrices() {
		Price price = repository.findById(1L).orElse(null);

		assertThat(price).isNotNull();
		assertThat(price.getCurrency()).isEqualTo("USD");
		assertThat(price.getPrice()).isPositive();
		assertThat(price.getVehicleId()).isEqualTo(1L);
	}
}
