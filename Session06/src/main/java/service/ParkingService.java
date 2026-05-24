package service;


import dto.TicketRequest;
import dto.TicketResponse;
import dto.TicketSummaryResponse;

import java.util.List;

public interface ParkingService {

    TicketResponse checkIn(TicketRequest request);

    TicketResponse checkOut(Long vehicleId);

    List<TicketSummaryResponse> getTicketSummary();
}