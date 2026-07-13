package com.musicevents.api.service;

import com.musicevents.api.dto.request.BandRequest;
import com.musicevents.api.dto.response.BandResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BandService {

    BandResponse create(BandRequest request);

    BandResponse findById(Long id);

    Page<BandResponse> findAll(Pageable pageable);

    Page<BandResponse> search(String query, Pageable pageable);

    BandResponse update(Long id, BandRequest request);

    void delete(Long id);
}
