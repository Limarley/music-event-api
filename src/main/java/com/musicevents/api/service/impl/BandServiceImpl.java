package com.musicevents.api.service.impl;

import com.musicevents.api.dto.request.BandRequest;
import com.musicevents.api.dto.response.BandResponse;
import com.musicevents.api.entity.Band;
import com.musicevents.api.exception.BusinessException;
import com.musicevents.api.exception.ResourceNotFoundException;
import com.musicevents.api.mapper.BandMapper;
import com.musicevents.api.repository.BandRepository;
import com.musicevents.api.service.BandService;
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
public class BandServiceImpl implements BandService {

    private final BandRepository bandRepository;
    private final BandMapper bandMapper;

    @Override
    @Transactional
    public BandResponse create(BandRequest request) {
        if (request.getEmail() != null && bandRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already in use: " + request.getEmail());
        }
        Band saved = bandRepository.save(bandMapper.toEntity(request));
        log.info("Band created with id: {}", saved.getId());
        return bandMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public BandResponse findById(Long id) {
        return bandRepository.findByIdAndActiveTrue(id)
                .map(bandMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Band", id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BandResponse> findAll(Pageable pageable) {
        return bandRepository.findAllByActiveTrue(pageable)
                .map(bandMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BandResponse> search(String query, Pageable pageable) {
        return bandRepository.searchBands(query, pageable)
                .map(bandMapper::toResponse);
    }

    @Override
    @Transactional
    public BandResponse update(Long id, BandRequest request) {
        Band band = bandRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Band", id));

        boolean emailChanged = request.getEmail() != null
                && !request.getEmail().equals(band.getEmail());

        if (emailChanged && bandRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already in use: " + request.getEmail());
        }

        bandMapper.updateEntity(band, request);
        Band updated = bandRepository.save(band);
        log.info("Band updated with id: {}", updated.getId());
        return bandMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Band band = bandRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Band", id));
        band.setActive(false);
        bandRepository.save(band);
        log.info("Band soft-deleted with id: {}", id);
    }
}
