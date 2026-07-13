package com.musicevents.api.service.impl;

import com.musicevents.api.dto.request.ProducerRequest;
import com.musicevents.api.dto.response.ProducerResponse;
import com.musicevents.api.entity.Producer;
import com.musicevents.api.exception.BusinessException;
import com.musicevents.api.exception.ResourceNotFoundException;
import com.musicevents.api.mapper.ProducerMapper;
import com.musicevents.api.repository.ProducerRepository;
import com.musicevents.api.service.ProducerService;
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
public class ProducerServiceImpl implements ProducerService {

    private final ProducerRepository producerRepository;
    private final ProducerMapper producerMapper;

    @Override
    @Transactional
    public ProducerResponse create(ProducerRequest request) {
        if (request.getEmail() != null && producerRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already in use: " + request.getEmail());
        }
        if (request.getCnpj() != null && producerRepository.existsByCnpj(request.getCnpj())) {
            throw new BusinessException("CNPJ already registered: " + request.getCnpj());
        }
        Producer saved = producerRepository.save(producerMapper.toEntity(request));
        log.info("Producer created with id: {}", saved.getId());
        return producerMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ProducerResponse findById(Long id) {
        return producerRepository.findByIdAndActiveTrue(id)
                .map(producerMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Producer", id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProducerResponse> findAll(Pageable pageable) {
        return producerRepository.findAllByActiveTrue(pageable)
                .map(producerMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProducerResponse> search(String query, Pageable pageable) {
        return producerRepository.searchProducers(query, pageable)
                .map(producerMapper::toResponse);
    }

    @Override
    @Transactional
    public ProducerResponse update(Long id, ProducerRequest request) {
        Producer producer = producerRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producer", id));

        if (request.getEmail() != null && !request.getEmail().equals(producer.getEmail())
                && producerRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already in use: " + request.getEmail());
        }
        if (request.getCnpj() != null && !request.getCnpj().equals(producer.getCnpj())
                && producerRepository.existsByCnpj(request.getCnpj())) {
            throw new BusinessException("CNPJ already registered: " + request.getCnpj());
        }

        producerMapper.updateEntity(producer, request);
        Producer updated = producerRepository.save(producer);
        log.info("Producer updated with id: {}", updated.getId());
        return producerMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Producer producer = producerRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producer", id));
        producer.setActive(false);
        producerRepository.save(producer);
        log.info("Producer soft-deleted with id: {}", id);
    }
}
