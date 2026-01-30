package gr.evka.intelligent_logistics_api.service;

import gr.evka.intelligent_logistics_api.entity.Vehicle;
import gr.evka.intelligent_logistics_api.enums.VehicleType;
import gr.evka.intelligent_logistics_api.factory.VehicleFactory;
import gr.evka.intelligent_logistics_api.repository.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
public class VehicleService {

    private final VehicleFactory vehicleFactory;
    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleFactory vehicleFactory,
                          VehicleRepository vehicleRepository) {
        this.vehicleFactory = vehicleFactory;
        this.vehicleRepository = vehicleRepository;
    }

    public void initFleet() {
        Vehicle truck = vehicleFactory.createVehicle(VehicleType.TRUCK, "TRK-001");
        Vehicle van = vehicleFactory.createVehicle(VehicleType.VAN, "VAN-001");
        Vehicle drone = vehicleFactory.createVehicle(VehicleType.DRONE, "DRN-001");

        vehicleRepository.save(truck);
        vehicleRepository.save(van);
        vehicleRepository.save(drone);
    }
}
