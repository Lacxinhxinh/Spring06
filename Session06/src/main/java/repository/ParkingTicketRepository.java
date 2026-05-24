package repository;

import dto.TicketSummaryResponse;
import entity.ParkingTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;


public interface ParkingTicketRepository
        extends JpaRepository<ParkingTicket, Long> {

    Optional<ParkingTicket>
    findByVehicleIdAndCheckOutTimeIsNull(Long vehicleId);

    @Query("""
            SELECT new com.example.demo.dto.TicketSummaryResponse(
                pt.id,
                v.licensePlate,
                z.name,
                pt.checkInTime,
                pt.checkOutTime
            )
            FROM ParkingTicket pt
            JOIN pt.vehicle v
            JOIN pt.zone z
            """)
    List<TicketSummaryResponse> getTicketSummary();
}