package com.musicevents.api.service.impl;

import com.musicevents.api.dto.request.ContractRequest;
import com.musicevents.api.dto.response.ContractResponse;
import com.musicevents.api.entity.Artist;
import com.musicevents.api.entity.Band;
import com.musicevents.api.entity.Contract;
import com.musicevents.api.entity.ContractStatus;
import com.musicevents.api.entity.Event;
import com.musicevents.api.exception.BusinessException;
import com.musicevents.api.exception.ResourceNotFoundException;
import com.musicevents.api.mapper.ContractMapper;
import com.musicevents.api.repository.ArtistRepository;
import com.musicevents.api.repository.BandRepository;
import com.musicevents.api.repository.ContractRepository;
import com.musicevents.api.repository.EventRepository;
import com.musicevents.api.service.ContractService;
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
public class ContractServiceImpl implements ContractService {

    private final ContractRepository contractRepository;
    private final EventRepository eventRepository;
    private final ArtistRepository artistRepository;
    private final BandRepository bandRepository;
    private final ContractMapper contractMapper;

    @Override
    @Transactional
    public ContractResponse create(ContractRequest request) {
        if (request.getArtistId() == null && request.getBandId() == null) {
            throw new BusinessException("Contract must have at least an artist or a band");
        }

        Event event = eventRepository.findByIdAndActiveTrue(request.getEventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event", request.getEventId()));

        Artist artist = resolveArtist(request.getArtistId());
        Band band = resolveBand(request.getBandId());

        Contract saved = contractRepository.save(contractMapper.toEntity(request, event, artist, band));
        log.info("Contract created with id: {}", saved.getId());
        return contractMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ContractResponse findById(Long id) {
        return contractRepository.findByIdAndActiveTrue(id)
                .map(contractMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Contract", id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ContractResponse> findAll(Pageable pageable) {
        return contractRepository.findAllByActiveTrue(pageable)
                .map(contractMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ContractResponse> findByEvent(Long eventId, Pageable pageable) {
        return contractRepository.findAllByActiveTrueAndEventId(eventId, pageable)
                .map(contractMapper::toResponse);
    }

    @Override
    @Transactional
    public ContractResponse update(Long id, ContractRequest request) {
        if (request.getArtistId() == null && request.getBandId() == null) {
            throw new BusinessException("Contract must have at least an artist or a band");
        }

        Contract contract = contractRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contract", id));

        Event event = eventRepository.findByIdAndActiveTrue(request.getEventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event", request.getEventId()));

        Artist artist = resolveArtist(request.getArtistId());
        Band band = resolveBand(request.getBandId());

        contractMapper.updateEntity(contract, request, event, artist, band);
        Contract updated = contractRepository.save(contract);
        log.info("Contract updated with id: {}", updated.getId());
        return contractMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public ContractResponse updateStatus(Long id, ContractStatus status) {
        Contract contract = contractRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contract", id));
        contract.setStatus(status);
        Contract updated = contractRepository.save(contract);
        log.info("Contract {} status changed to {}", id, status);
        return contractMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Contract contract = contractRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contract", id));
        contract.setActive(false);
        contractRepository.save(contract);
        log.info("Contract soft-deleted with id: {}", id);
    }

    private Artist resolveArtist(Long artistId) {
        if (artistId == null) return null;
        return artistRepository.findByIdAndActiveTrue(artistId)
                .orElseThrow(() -> new ResourceNotFoundException("Artist", artistId));
    }

    private Band resolveBand(Long bandId) {
        if (bandId == null) return null;
        return bandRepository.findByIdAndActiveTrue(bandId)
                .orElseThrow(() -> new ResourceNotFoundException("Band", bandId));
    }
}
