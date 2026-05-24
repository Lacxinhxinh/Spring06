package dto;

import entity.VehicleType;

public class VehicleCreateRequest {

    private String licensePlate;

    private String color;

    private VehicleType vehicleType;

    public VehicleCreateRequest() {
    }

    public VehicleCreateRequest(
            String licensePlate,
            String color,
            VehicleType vehicleType
    ) {
        this.licensePlate = licensePlate;
        this.color = color;
        this.vehicleType = vehicleType;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }
}