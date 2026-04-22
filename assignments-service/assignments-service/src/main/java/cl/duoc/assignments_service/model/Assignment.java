package cl.duoc.assignments_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "assignments")
public class Assignment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderCode;
    private String driverName;
    private String vehicleCode;
    private String status;

    public Assignment() {
    }

    public Assignment(Long id, String orderCode, String driverName, String vehicleCode, String status) {
        this.id = id;
        this.orderCode = orderCode;
        this.driverName = driverName;
        this.vehicleCode = vehicleCode;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public String getDriverName() {
        return driverName;
    }

    public String getVehicleCode() {
        return vehicleCode;
    }

    public String getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public void setVehicleCode(String vehicleCode) {
        this.vehicleCode = vehicleCode;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
