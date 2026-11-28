package pl.wsb.czydojade.stops.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.czydojade.stops.entity.Stop;

import java.util.List;

public interface StopRepository extends JpaRepository<Stop, Long> {

    @Query("SELECT DISTINCT s FROM LineStop ls JOIN ls.stop s WHERE ls.direction = :direction")
    List<Stop> findDistinctStopsByDirection(@Param("direction") String direction);
}
