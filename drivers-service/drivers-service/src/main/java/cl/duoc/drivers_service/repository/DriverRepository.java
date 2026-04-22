package cl.duoc.drivers_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.drivers_service.model.Driver;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long>  {
    
}
