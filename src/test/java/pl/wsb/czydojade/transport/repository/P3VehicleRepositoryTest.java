package pl.wsb.czydojade.transport.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
@Sql("/sql/p3.sql")
class P3VehicleRepositoryTest {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Test
    @DisplayName("P3 summarizes assigned vehicles per line by total capacity descending")
    void summarizesAssignedVehiclesPerLineByTotalCapacityDescending() {
        List<LineCapacitySummary> summaries = vehicleRepository.summarizeCapacityByLine();

        assertThat(summaries)
                .extracting(LineCapacitySummary::getLineNumber, LineCapacitySummary::getVehicleCount,
                        LineCapacitySummary::getTotalCapacity)
                .containsExactly(
                        tuple("145", 2L, 250L),
                        tuple("7", 1L, 200L),
                        tuple("10", 1L, 180L));
    }
}
