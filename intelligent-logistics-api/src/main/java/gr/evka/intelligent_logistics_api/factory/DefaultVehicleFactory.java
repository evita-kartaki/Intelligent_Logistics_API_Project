package gr.evka.intelligent_logistics_api.factory;

import gr.evka.intelligent_logistics_api.entity.Vehicle;
import gr.evka.intelligent_logistics_api.enums.VehicleType;
import org.springframework.stereotype.Service;

@Service
public class DefaultVehicleFactory implements VehicleFactory {

    @Override
    public Vehicle createVehicle(VehicleType type, String licensePlate) {
        Vehicle vehicle = new Vehicle();
        vehicle.setType(type);
        vehicle.setLicensePlate(licensePlate);

        switch (type) {
            case TRUCK -> {
                vehicle.setCapacity(1000);
                vehicle.setSpeed(80);
            }
            case VAN -> {
                vehicle.setCapacity(500);
                vehicle.setSpeed(100);
            }
            case DRONE -> {
                vehicle.setCapacity(50);
                vehicle.setSpeed(120);
            }
        }
        return vehicle;
    }
}
