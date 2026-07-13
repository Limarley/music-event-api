package com.musicevents.api.controller.v1;

import com.musicevents.api.dto.request.PaymentRequest;
import com.musicevents.api.dto.response.PaymentResponse;
import com.musicevents.api.entity.PaymentStatus;
import com.musicevents.api.service.PaymentService;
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
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
@Tag(name = "Payments", description = "Endpoints for managing contract payments")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    @Operation(summary = "Register a new payment")
    public ResponseEntity<ApiResponse<PaymentResponse>> create(@Valid @RequestBody PaymentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(paymentService.create(request), "Payment registered successfully"));
    }

    @GetMapping
    @Operation(summary = "List all payments with pagination and optional contract filter")
    public ResponseEntity<ApiResponse<Page<PaymentResponse>>> findAll(
            @Parameter(description = "Filter by contract ID")
            @RequestParam(required = false) Long contractId,
            @PageableDefault(size = 10, sort = "createdAt") Pageable pageable) {

        Page<PaymentResponse> page = (contractId != null)
                ? paymentService.findByContract(contractId, pageable)
                : paymentService.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(page, "Payments retrieved successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Find payment by ID")
    public ResponseEntity<ApiResponse<PaymentResponse>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(paymentService.findById(id), "Payment retrieved successfully"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a payment")
    public ResponseEntity<ApiResponse<PaymentResponse>> update(
            @PathVariable Long id, @Valid @RequestBody PaymentRequest request) {
        return ResponseEntity.ok(ApiResponse.success(paymentService.update(id, request), "Payment updated successfully"));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update payment status")
    public ResponseEntity<ApiResponse<PaymentResponse>> updateStatus(
            @PathVariable Long id,
            @RequestParam PaymentStatus status) {
        return ResponseEntity.ok(ApiResponse.success(paymentService.updateStatus(id, status), "Payment status updated successfully"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Soft delete a payment")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        paymentService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Payment deleted successfully"));
    }
}
