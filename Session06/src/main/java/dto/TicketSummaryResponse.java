package dto;

import java.time.LocalDateTime;

public class TicketSummaryResponse {

    private Long ticketId;

    private String licensePlate;

    private String zoneName;

    private LocalDateTime checkInTime;

    private LocalDateTime checkOutTime;

    public TicketSummaryResponse(
            Long ticketId,
            String licensePlate,
            String zoneName,
            LocalDateTime checkInTime,
            LocalDateTime checkOutTime
    ) {
        this.ticketId = ticketId;
        this.licensePlate = licensePlate;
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

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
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
