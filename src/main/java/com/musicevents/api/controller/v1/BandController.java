package com.musicevents.api.controller.v1;

import com.musicevents.api.dto.request.BandRequest;
import com.musicevents.api.dto.response.BandResponse;
import com.musicevents.api.service.BandService;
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
@RequestMapping("/api/v1/bands")
@RequiredArgsConstructor
@Tag(name = "Bands", description = "Endpoints for managing bands")
public class BandController {

    private final BandService bandService;

    @PostMapping
    @Operation(summary = "Create a new band")
    public ResponseEntity<ApiResponse<BandResponse>> create(@Valid @RequestBody BandRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(bandService.create(request), "Band created successfully"));
    }

    @GetMapping
    @Operation(summary = "List all bands with pagination and optional search")
    public ResponseEntity<ApiResponse<Page<BandResponse>>> findAll(
            @Parameter(description = "Search by name or genre")
            @RequestParam(required = false) String search,
            @PageableDefault(size = 10, sort = "name") Pageable pageable) {

        Page<BandResponse> page = (search != null && !search.isBlank())
                ? bandService.search(search, pageable)
                : bandService.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(page, "Bands retrieved successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Find band by ID")
    public ResponseEntity<ApiResponse<BandResponse>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(bandService.findById(id), "Band retrieved successfully"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing band")
    public ResponseEntity<ApiResponse<BandResponse>> update(
            @PathVariable Long id, @Valid @RequestBody BandRequest request) {
        return ResponseEntity.ok(ApiResponse.success(bandService.update(id, request), "Band updated successfully"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Soft delete a band")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        bandService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Band deleted successfully"));
    }
}
