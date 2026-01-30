package gr.evka.intelligent_logistics_api.controller;

import gr.evka.intelligent_logistics_api.service.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping("/init")
    public ResponseEntity<Void> initFleet() {
        vehicleService.initFleet();
        return ResponseEntity.ok().build();
    }
}
