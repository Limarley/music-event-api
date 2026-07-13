package com.musicevents.api.controller.v1;

import com.musicevents.api.dto.request.VenueRequest;
import com.musicevents.api.dto.response.VenueResponse;
import com.musicevents.api.service.VenueService;
import com.musicevents.api.utils.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/venues")
@RequiredArgsConstructor
@Tag(name = "Venues", description = "Endpoints for managing event venues")
public class VenueController {

    private final VenueService venueService;

    @PostMapping
    @Operation(summary = "Create a new venue")
    public ResponseEntity<ApiResponse<VenueResponse>> create(@Valid @RequestBody VenueRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(venueService.create(request), "Venue created successfully"));
    }

    @GetMapping
    @Operation(summary = "List all venues with pagination and optional search")
    public ResponseEntity<ApiResponse<Page<VenueResponse>>> findAll(
            @Parameter(description = "Search by name, city or state")
            @RequestParam(required = false) String search,
            @PageableDefault(size = 10, sort = "name") Pageable pageable) {

        Page<VenueResponse> page = (search != null && !search.isBlank())
                ? venueService.search(search, pageable)
                : venueService.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(page, "Venues retrieved successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Find venue by ID")
    public ResponseEntity<ApiResponse<VenueResponse>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(venueService.findById(id), "Venue retrieved successfully"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing venue")
    public ResponseEntity<ApiResponse<VenueResponse>> update(
            @PathVariable Long id, @Valid @RequestBody VenueRequest request) {
        return ResponseEntity.ok(ApiResponse.success(venueService.update(id, request), "Venue updated successfully"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Soft delete a venue")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        venueService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Venue deleted successfully"));
    }
}
