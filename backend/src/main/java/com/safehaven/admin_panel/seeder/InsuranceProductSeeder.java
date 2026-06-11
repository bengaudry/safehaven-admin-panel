package com.safehaven.admin_panel.seeder;

import com.safehaven.admin_panel.model.InsuranceProduct;
import com.safehaven.admin_panel.model.ProductType;
import com.safehaven.admin_panel.repository.InsuranceProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class InsuranceProductSeeder implements CommandLineRunner {

    private final InsuranceProductRepository repository;

    public InsuranceProductSeeder(InsuranceProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        repository.deleteAll();
        repository.save(new InsuranceProduct("Travel Safe Plus", ProductType.TRAVEL, BigDecimal.valueOf(20)));
        repository.save(new InsuranceProduct("Home Protect Basic", ProductType.HOME, BigDecimal.valueOf(30), false));
    }
}
