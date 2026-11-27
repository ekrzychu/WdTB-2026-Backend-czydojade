package pl.wsb.czydojade.transport.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.czydojade.transport.entity.Vehicle;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class VehicleRepositoryTest {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Test
    void findsOnlyVehiclesOfGivenLine() {
        List<Vehicle> vehicles = vehicleRepository.findByLine_Number("7");

        assertThat(vehicles)
                .extracting(Vehicle::getFleetNumber)
                .containsExactly("2201");
    }
}