package com.musicevents.api.service.impl;

import com.musicevents.api.dto.request.ArtistRequest;
import com.musicevents.api.dto.response.ArtistResponse;
import com.musicevents.api.entity.Artist;
import com.musicevents.api.exception.BusinessException;
import com.musicevents.api.exception.ResourceNotFoundException;
import com.musicevents.api.mapper.ArtistMapper;
import com.musicevents.api.repository.ArtistRepository;
import com.musicevents.api.service.ArtistService;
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
public class ArtistServiceImpl implements ArtistService {

    private final ArtistRepository artistRepository;
    private final ArtistMapper artistMapper;

    @Override
    @Transactional
    public ArtistResponse create(ArtistRequest request) {
        if (request.getEmail() != null && artistRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already in use: " + request.getEmail());
        }
        Artist saved = artistRepository.save(artistMapper.toEntity(request));
        log.info("Artist created with id: {}", saved.getId());
        return artistMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ArtistResponse findById(Long id) {
        return artistRepository.findByIdAndActiveTrue(id)
                .map(artistMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Artist", id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ArtistResponse> findAll(Pageable pageable) {
        return artistRepository.findAllByActiveTrue(pageable)
                .map(artistMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ArtistResponse> search(String query, Pageable pageable) {
        return artistRepository.searchArtists(query, pageable)
                .map(artistMapper::toResponse);
    }

    @Override
    @Transactional
    public ArtistResponse update(Long id, ArtistRequest request) {
        Artist artist = artistRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artist", id));

        boolean emailChanged = request.getEmail() != null
                && !request.getEmail().equals(artist.getEmail());

        if (emailChanged && artistRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already in use: " + request.getEmail());
        }

        artistMapper.updateEntity(artist, request);
        Artist updated = artistRepository.save(artist);
        log.info("Artist updated with id: {}", updated.getId());
        return artistMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Artist artist = artistRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artist", id));
        artist.setActive(false);
        artistRepository.save(artist);
        log.info("Artist soft-deleted with id: {}", id);
    }
}
