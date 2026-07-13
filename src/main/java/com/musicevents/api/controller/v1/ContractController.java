package com.musicevents.api.controller.v1;

import com.musicevents.api.dto.request.ContractRequest;
import com.musicevents.api.dto.response.ContractResponse;
import com.musicevents.api.entity.ContractStatus;
import com.musicevents.api.service.ContractService;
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
@RequestMapping("/api/v1/contracts")
@RequiredArgsConstructor
@Tag(name = "Contracts", description = "Endpoints for managing artist/band contracts")
public class ContractController {

    private final ContractService contractService;

    @PostMapping
    @Operation(summary = "Create a new contract")
    public ResponseEntity<ApiResponse<ContractResponse>> create(@Valid @RequestBody ContractRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(contractService.create(request), "Contract created successfully"));
    }

    @GetMapping
    @Operation(summary = "List all contracts with pagination and optional event filter")
    public ResponseEntity<ApiResponse<Page<ContractResponse>>> findAll(
            @Parameter(description = "Filter by event ID")
            @RequestParam(required = false) Long eventId,
            @PageableDefault(size = 10, sort = "createdAt") Pageable pageable) {

        Page<ContractResponse> page = (eventId != null)
                ? contractService.findByEvent(eventId, pageable)
                : contractService.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(page, "Contracts retrieved successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Find contract by ID")
    public ResponseEntity<ApiResponse<ContractResponse>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(contractService.findById(id), "Contract retrieved successfully"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing contract")
    public ResponseEntity<ApiResponse<ContractResponse>> update(
            @PathVariable Long id, @Valid @RequestBody ContractRequest request) {
        return ResponseEntity.ok(ApiResponse.success(contractService.update(id, request), "Contract updated successfully"));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update contract status")
    public ResponseEntity<ApiResponse<ContractResponse>> updateStatus(
            @PathVariable Long id,
            @RequestParam ContractStatus status) {
        return ResponseEntity.ok(ApiResponse.success(contractService.updateStatus(id, status), "Contract status updated successfully"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Soft delete a contract")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        contractService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Contract deleted successfully"));
    }
}
