package com.musicevents.api.service.impl;

import com.musicevents.api.dto.request.VenueRequest;
import com.musicevents.api.dto.response.VenueResponse;
import com.musicevents.api.entity.Venue;
import com.musicevents.api.exception.ResourceNotFoundException;
import com.musicevents.api.mapper.VenueMapper;
import com.musicevents.api.repository.VenueRepository;
import com.musicevents.api.service.VenueService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@SuppressWarnings("null")
@Slf4j
@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;
    private final VenueMapper venueMapper;

    @Override
    @Transactional
    public VenueResponse create(VenueRequest request) {
        Venue saved = venueRepository.save(venueMapper.toEntity(request));
        log.info("Venue created with id: {}", saved.getId());
        return venueMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public VenueResponse findById(Long id) {
        return venueRepository.findByIdAndActiveTrue(id)
                .map(venueMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Venue", id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<VenueResponse> findAll(Pageable pageable) {
        return venueRepository.findAllByActiveTrue(pageable)
                .map(venueMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<VenueResponse> search(String query, Pageable pageable) {
        return venueRepository.searchVenues(query, pageable)
                .map(venueMapper::toResponse);
    }

    @Override
    @Transactional
    public VenueResponse update(Long id, VenueRequest request) {
        Venue venue = venueRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue", id));
        venueMapper.updateEntity(venue, request);
        Venue updated = venueRepository.save(venue);
        log.info("Venue updated with id: {}", updated.getId());
        return venueMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Venue venue = venueRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue", id));
        venue.setActive(false);
        venueRepository.save(venue);
        log.info("Venue soft-deleted with id: {}", id);
    }
}
