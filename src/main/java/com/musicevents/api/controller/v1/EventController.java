package com.musicevents.api.controller.v1;

import com.musicevents.api.dto.request.EventRequest;
import com.musicevents.api.dto.response.EventResponse;
import com.musicevents.api.entity.EventStatus;
import com.musicevents.api.service.EventService;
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
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
@Tag(name = "Events", description = "Endpoints for managing music events")
public class EventController {

    private final EventService eventService;

    @PostMapping
    @Operation(summary = "Create a new event")
    public ResponseEntity<ApiResponse<EventResponse>> create(@Valid @RequestBody EventRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(eventService.create(request), "Event created successfully"));
    }

    @GetMapping
    @Operation(summary = "List all events with pagination, optional search or status filter")
    public ResponseEntity<ApiResponse<Page<EventResponse>>> findAll(
            @Parameter(description = "Search by name, city or producer")
            @RequestParam(required = false) String search,
            @Parameter(description = "Filter by status: DRAFT, PUBLISHED, CANCELLED, COMPLETED")
            @RequestParam(required = false) EventStatus status,
            @PageableDefault(size = 10, sort = "eventDate") Pageable pageable) {

        Page<EventResponse> page;
        if (search != null && !search.isBlank()) {
            page = eventService.search(search, pageable);
        } else if (status != null) {
            page = eventService.findByStatus(status, pageable);
        } else {
            page = eventService.findAll(pageable);
        }
        return ResponseEntity.ok(ApiResponse.success(page, "Events retrieved successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Find event by ID")
    public ResponseEntity<ApiResponse<EventResponse>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(eventService.findById(id), "Event retrieved successfully"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing event")
    public ResponseEntity<ApiResponse<EventResponse>> update(
            @PathVariable Long id, @Valid @RequestBody EventRequest request) {
        return ResponseEntity.ok(ApiResponse.success(eventService.update(id, request), "Event updated successfully"));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update event status")
    public ResponseEntity<ApiResponse<EventResponse>> updateStatus(
            @PathVariable Long id,
            @RequestParam EventStatus status) {
        return ResponseEntity.ok(ApiResponse.success(eventService.updateStatus(id, status), "Event status updated successfully"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Soft delete an event")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        eventService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Event deleted successfully"));
    }
}
