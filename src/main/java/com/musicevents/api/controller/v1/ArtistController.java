package com.musicevents.api.controller.v1;

import com.musicevents.api.dto.request.ArtistRequest;
import com.musicevents.api.dto.response.ArtistResponse;
import com.musicevents.api.service.ArtistService;
import com.musicevents.api.utils.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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
@RequestMapping("/api/v1/artists")
@RequiredArgsConstructor
@Tag(name = "Artists", description = "Endpoints for managing artists")
public class ArtistController {

    private final ArtistService artistService;

    @PostMapping
    @Operation(summary = "Create a new artist")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Artist created successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Email already in use"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "422", description = "Validation failed")
    })
    public ResponseEntity<ApiResponse<ArtistResponse>> create(
            @Valid @RequestBody ArtistRequest request) {

        ArtistResponse response = artistService.create(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Artist created successfully"));
    }

    @GetMapping
    @Operation(summary = "List all active artists with pagination, search and sorting")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Artists retrieved successfully")
    })
    public ResponseEntity<ApiResponse<Page<ArtistResponse>>> findAll(
            @Parameter(description = "Search by name, stage name or genre")
            @RequestParam(required = false) String search,
            @PageableDefault(size = 10, sort = "name") Pageable pageable) {

        Page<ArtistResponse> page = (search != null && !search.isBlank())
                ? artistService.search(search, pageable)
                : artistService.findAll(pageable);

        return ResponseEntity.ok(ApiResponse.success(page, "Artists retrieved successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Find artist by ID")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Artist found"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Artist not found")
    })
    public ResponseEntity<ApiResponse<ArtistResponse>> findById(
            @Parameter(description = "Artist ID") @PathVariable Long id) {

        return ResponseEntity.ok(ApiResponse.success(artistService.findById(id), "Artist retrieved successfully"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing artist")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Artist updated successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Artist not found"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "422", description = "Validation failed")
    })
    public ResponseEntity<ApiResponse<ArtistResponse>> update(
            @Parameter(description = "Artist ID") @PathVariable Long id,
            @Valid @RequestBody ArtistRequest request) {

        return ResponseEntity.ok(ApiResponse.success(artistService.update(id, request), "Artist updated successfully"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Soft delete an artist (sets active = false)")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Artist deleted successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Artist not found")
    })
    public ResponseEntity<ApiResponse<Void>> delete(
            @Parameter(description = "Artist ID") @PathVariable Long id) {

        artistService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Artist deleted successfully"));
    }
}
