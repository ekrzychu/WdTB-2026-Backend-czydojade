package pl.wsb.czydojade.transport.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.czydojade.transport.entity.Vehicle;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Sql("/sql/p1.sql")
class P1VehicleRepositoryTest {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Test
    @DisplayName("P1 finds vehicles of a given line ordered by fleet number ascending")
    void findsVehiclesOfGivenLineOrderedByFleetNumberAscending() {
        List<Vehicle> vehicles = vehicleRepository.findByLine_NumberOrderByFleetNumberAsc("7");

        assertThat(vehicles)
                .extracting(Vehicle::getFleetNumber)
                .containsExactly("2200", "2201");
    }
}
