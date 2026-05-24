package controller;

import dto.ApiResponse;
import dto.PageResponse;
import dto.VehicleCreateRequest;
import dto.VehicleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import service.VehicleService;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping
    public ApiResponse<VehicleResponse> createVehicle(
            @RequestBody VehicleCreateRequest request
    ) {

        VehicleResponse response =
                vehicleService.createVehicle(request);

        return new ApiResponse<>(
                true,
                "Create vehicle successfully",
                response
        );
    }

    @GetMapping
    public ApiResponse<PageResponse<VehicleResponse>>
    getVehicles(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(required = false)
            String sortBy,

            @RequestParam(required = false)
            String direction,

            @RequestParam(required = false)
            String keyword
    ) {

        PageResponse<VehicleResponse> result =
                vehicleService.getPagedVehicles(
                        page,
                        size,
                        sortBy,
                        direction,
                        keyword
                );

        return new ApiResponse<>(
                true,
                "Get vehicles successfully",
                result
        );
    }
}