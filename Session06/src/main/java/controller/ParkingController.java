package controller;

import dto.ApiResponse;
import dto.TicketRequest;
import dto.TicketResponse;
import dto.TicketSummaryResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import service.ParkingService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
public class ParkingController {

    @Autowired
    private ParkingService parkingService;

    @PostMapping("/check-in")
    public ApiResponse<TicketResponse> checkIn(
            @RequestBody TicketRequest request
    ) {

        TicketResponse response =
                parkingService.checkIn(request);

        return new ApiResponse<>(
                true,
                "Check-in successfully",
                response
        );
    }

    @PutMapping("/check-out/{vehicleId}")
    public ApiResponse<TicketResponse> checkOut(
            @PathVariable Long vehicleId
    ) {

        TicketResponse response =
                parkingService.checkOut(vehicleId);

        return new ApiResponse<>(
                true,
                "Check-out successfully",
                response
        );
    }

    @GetMapping("/summary")
    public ApiResponse<List<TicketSummaryResponse>>
    getSummary() {

        List<TicketSummaryResponse> response =
                parkingService.getTicketSummary();

        return new ApiResponse<>(
                true,
                "Get ticket summary successfully",
                response
        );
    }
}