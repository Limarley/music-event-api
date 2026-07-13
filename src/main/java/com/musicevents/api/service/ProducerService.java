package com.musicevents.api.service;

import com.musicevents.api.dto.request.ProducerRequest;
import com.musicevents.api.dto.response.ProducerResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProducerService {

    ProducerResponse create(ProducerRequest request);

    ProducerResponse findById(Long id);

    Page<ProducerResponse> findAll(Pageable pageable);

    Page<ProducerResponse> search(String query, Pageable pageable);

    ProducerResponse update(Long id, ProducerRequest request);

    void delete(Long id);
}
