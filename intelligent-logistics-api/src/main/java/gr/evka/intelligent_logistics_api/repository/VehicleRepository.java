package gr.evka.intelligent_logistics_api.repository;

import gr.evka.intelligent_logistics_api.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}
