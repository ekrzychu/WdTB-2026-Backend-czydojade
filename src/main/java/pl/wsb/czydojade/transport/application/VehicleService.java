package pl.wsb.czydojade.transport.application;

import org.springframework.stereotype.Service;
import pl.wsb.czydojade.transport.repository.VehicleRepository;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }
}
