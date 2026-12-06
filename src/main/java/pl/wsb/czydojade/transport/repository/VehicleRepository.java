package pl.wsb.czydojade.transport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.czydojade.transport.entity.Vehicle;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByLine_Number(String number);

    List<Vehicle> findByLine_NumberOrderByFleetNumberAsc(String number);

    @Query("""
            select l.number as lineNumber, count(v) as vehicleCount, sum(v.capacity) as totalCapacity
            from Vehicle v
            join v.line l
            group by l.number
            order by totalCapacity desc
            """)
    List<LineCapacitySummary> summarizeCapacityByLine();
}
