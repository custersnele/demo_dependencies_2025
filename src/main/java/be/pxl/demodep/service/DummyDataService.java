package be.pxl.demodep.service;

import be.pxl.demodep.domain.HomeAddress;
import com.github.javafaker.Address;
import com.github.javafaker.Faker;
import org.springframework.stereotype.Service;

@Service
public class DummyDataService {
    private static final Faker faker = new Faker();


    public HomeAddress createRandomAddress() {
        Address address = faker.address();
        return new HomeAddress(address.streetAddress(),
                address.zipCode(),
                address.city());
    }
}
