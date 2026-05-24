package dto;

import java.time.LocalDateTime;

public class TicketResponse {

    private Long ticketId;

    private String vehiclePlate;

    private String zoneName;

    private LocalDateTime checkInTime;

    private LocalDateTime checkOutTime;

    public TicketResponse() {
    }

    public TicketResponse(
            Long ticketId,
            String vehiclePlate,
            String zoneName,
            LocalDateTime checkInTime,
            LocalDateTime checkOutTime
    ) {
        this.ticketId = ticketId;
        this.vehiclePlate = vehiclePlate;
        this.zoneName = zoneName;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
    }

    public Long getTicketId() {
        return ticketId;
    }

    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }

    public String getVehiclePlate() {
        return vehiclePlate;
    }

    public void setVehiclePlate(String vehiclePlate) {
        this.vehiclePlate = vehiclePlate;
    }

    public String getZoneName() {
        return zoneName;
    }

    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }

    public LocalDateTime getCheckInTime() {
        return checkInTime;
    }

    public void setCheckInTime(LocalDateTime checkInTime) {
        this.checkInTime = checkInTime;
    }

    public LocalDateTime getCheckOutTime() {
        return checkOutTime;
    }

    public void setCheckOutTime(LocalDateTime checkOutTime) {
        this.checkOutTime = checkOutTime;
    }
}
