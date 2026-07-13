package com.musicevents.api.service;

import com.musicevents.api.dto.request.ArtistRequest;
import com.musicevents.api.dto.response.ArtistResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ArtistService {

    ArtistResponse create(ArtistRequest request);

    ArtistResponse findById(Long id);

    Page<ArtistResponse> findAll(Pageable pageable);

    Page<ArtistResponse> search(String query, Pageable pageable);

    ArtistResponse update(Long id, ArtistRequest request);

    void delete(Long id);
}
