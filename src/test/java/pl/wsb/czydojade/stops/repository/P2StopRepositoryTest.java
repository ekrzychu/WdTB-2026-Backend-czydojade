package pl.wsb.czydojade.stops.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.czydojade.stops.entity.Stop;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Sql("/sql/p2.sql")
class P2StopRepositoryTest {

    @Autowired
    private StopRepository stopRepository;

    @Test
    @DisplayName("P2 finds distinct stops for a given direction")
    void findsDistinctStopsForGivenDirection() {
        List<Stop> stops = stopRepository.findDistinctStopsByDirection("Klecina");

        assertThat(stops)
                .extracting(Stop::getCode)
                .containsExactlyInAnyOrder("ST001", "ST003");
    }
}
