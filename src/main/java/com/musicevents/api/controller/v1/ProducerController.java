package com.musicevents.api.controller.v1;

import com.musicevents.api.dto.request.ProducerRequest;
import com.musicevents.api.dto.response.ProducerResponse;
import com.musicevents.api.service.ProducerService;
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
@RequestMapping("/api/v1/producers")
@RequiredArgsConstructor
@Tag(name = "Producers", description = "Endpoints for managing producers")
public class ProducerController {

    private final ProducerService producerService;

    @PostMapping
    @Operation(summary = "Create a new producer")
    public ResponseEntity<ApiResponse<ProducerResponse>> create(@Valid @RequestBody ProducerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(producerService.create(request), "Producer created successfully"));
    }

    @GetMapping
    @Operation(summary = "List all producers with pagination and optional search")
    public ResponseEntity<ApiResponse<Page<ProducerResponse>>> findAll(
            @Parameter(description = "Search by name or company name")
            @RequestParam(required = false) String search,
            @PageableDefault(size = 10, sort = "name") Pageable pageable) {

        Page<ProducerResponse> page = (search != null && !search.isBlank())
                ? producerService.search(search, pageable)
                : producerService.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(page, "Producers retrieved successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Find producer by ID")
    public ResponseEntity<ApiResponse<ProducerResponse>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(producerService.findById(id), "Producer retrieved successfully"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing producer")
    public ResponseEntity<ApiResponse<ProducerResponse>> update(
            @PathVariable Long id, @Valid @RequestBody ProducerRequest request) {
        return ResponseEntity.ok(ApiResponse.success(producerService.update(id, request), "Producer updated successfully"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Soft delete a producer")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        producerService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Producer deleted successfully"));
    }
}
