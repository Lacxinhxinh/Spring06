package service;

import dto.PageResponse;
import dto.VehicleCreateRequest;
import dto.VehicleResponse;

public interface VehicleService {

    VehicleResponse createVehicle(
            VehicleCreateRequest request
    );

    PageResponse<VehicleResponse> getPagedVehicles(
            int page,
            int size,
            String sortBy,
            String direction,
            String keyword
    );
}