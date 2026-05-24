package repository;

import dto.TicketRequest;
import dto.TicketResponse;
import dto.TicketSummaryResponse;
import entity.ParkingTicket;
import entity.Vehicle;
import entity.Zone;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import service.ParkingService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParkingServiceImpl implements ParkingService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private ZoneRepository zoneRepository;

    @Autowired
    private ParkingTicketRepository parkingTicketRepository;

    @Override
    @Transactional
    public TicketResponse checkIn(TicketRequest request) {

        Vehicle vehicle = vehicleRepository
                .findById(request.getVehicleId())
                .orElseThrow(() ->
                        new RuntimeException("Vehicle not found")
                );

        Zone zone = zoneRepository
                .findById(request.getZoneId())
                .orElseThrow(() ->
                        new RuntimeException("Zone not found")
                );

        if (zone.getOccupiedSpots() >= zone.getCapacity()) {
            throw new RuntimeException("Zone is full");
        }

        ParkingTicket ticket = new ParkingTicket();

        ticket.setVehicle(vehicle);
        ticket.setZone(zone);
        ticket.setCheckInTime(LocalDateTime.now());

        zone.setOccupiedSpots(
                zone.getOccupiedSpots() + 1
        );

        parkingTicketRepository.save(ticket);

        zoneRepository.save(zone);

        return new TicketResponse(
                ticket.getId(),
                vehicle.getLicensePlate(),
                zone.getName(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime()
        );
    }

    @Override
    @Transactional
    public TicketResponse checkOut(Long vehicleId) {

        ParkingTicket ticket =
                parkingTicketRepository
                        .findByVehicleIdAndCheckOutTimeIsNull(vehicleId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Active ticket not found"
                                )
                        );

        ticket.setCheckOutTime(LocalDateTime.now());

        Zone zone = ticket.getZone();

        zone.setOccupiedSpots(
                zone.getOccupiedSpots() - 1
        );

        parkingTicketRepository.save(ticket);

        zoneRepository.save(zone);

        return new TicketResponse(
                ticket.getId(),
                ticket.getVehicle().getLicensePlate(),
                zone.getName(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime()
        );
    }

    @Override
    public List<TicketSummaryResponse> getTicketSummary() {

        return parkingTicketRepository.getTicketSummary();
    }
}