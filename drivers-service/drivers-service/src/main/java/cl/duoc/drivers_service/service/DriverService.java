package cl.duoc.drivers_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.duoc.drivers_service.model.Driver;
import cl.duoc.drivers_service.repository.DriverRepository;

@Service
public class DriverService {
     private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public List<Driver> findAll() {
        return driverRepository.findAll();
    }

    public Driver save(Driver driver) {
        return driverRepository.save(driver);
    }

    public Driver findById(Long id) {
        return driverRepository.findById(id).orElse(null);
    }
    
}
