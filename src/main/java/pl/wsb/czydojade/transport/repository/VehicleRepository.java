package pl.wsb.czydojade.transport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.czydojade.transport.entity.Vehicle;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByLine_Number(String number);

    List<Vehicle> findByLine_NumberOrderByFleetNumberAsc(String number);
}
