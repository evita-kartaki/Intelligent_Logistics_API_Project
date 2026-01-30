package gr.evka.intelligent_logistics_api.factory;

import gr.evka.intelligent_logistics_api.entity.Vehicle;
import gr.evka.intelligent_logistics_api.enums.VehicleType;

public interface VehicleFactory {
    Vehicle createVehicle(VehicleType type, String licensePlate);
}
