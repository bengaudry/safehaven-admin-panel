package com.safehaven.admin_panel.seeder;

import com.safehaven.admin_panel.model.Cover;
import com.safehaven.admin_panel.model.InsuranceProduct;
import com.safehaven.admin_panel.model.ProductType;
import com.safehaven.admin_panel.repository.InsuranceProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final InsuranceProductRepository repository;

    public DatabaseSeeder(InsuranceProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        repository.deleteAll();

        InsuranceProduct travelSafePlus = new InsuranceProduct("Travel Safe Plus", ProductType.TRAVEL, BigDecimal.valueOf(20));
        Cover medicalEmergency = new Cover("Medical Emergency", "MEDICAL", BigDecimal.valueOf(50000));
        medicalEmergency.setProduct(travelSafePlus);
        Cover lostBaggage = new Cover("Lost Baggage", "BAGGAGE", BigDecimal.valueOf(1500));
        lostBaggage.setProduct(travelSafePlus);
        travelSafePlus.setCovers(List.of(medicalEmergency, lostBaggage));
        this.repository.save(travelSafePlus);

        InsuranceProduct homeProtectBasic = new InsuranceProduct("Home Protect Basic", ProductType.HOME, BigDecimal.valueOf(30), false);
        Cover fireAndWaterDamage = new Cover("Water and Fire Damage", "PROPERTY", BigDecimal.valueOf(100000));
        fireAndWaterDamage.setProduct(homeProtectBasic);
        homeProtectBasic.setCovers(List.of(fireAndWaterDamage));
        this.repository.save(homeProtectBasic);
    }

}
