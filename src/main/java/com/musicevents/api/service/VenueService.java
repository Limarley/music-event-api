package com.musicevents.api.service;

import com.musicevents.api.dto.request.VenueRequest;
import com.musicevents.api.dto.response.VenueResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface VenueService {

    VenueResponse create(VenueRequest request);

    VenueResponse findById(Long id);

    Page<VenueResponse> findAll(Pageable pageable);

    Page<VenueResponse> search(String query, Pageable pageable);

    VenueResponse update(Long id, VenueRequest request);

    void delete(Long id);
}
