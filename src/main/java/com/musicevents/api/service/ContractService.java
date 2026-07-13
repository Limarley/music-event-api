package com.musicevents.api.service;

import com.musicevents.api.dto.request.ContractRequest;
import com.musicevents.api.dto.response.ContractResponse;
import com.musicevents.api.entity.ContractStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ContractService {

    ContractResponse create(ContractRequest request);

    ContractResponse findById(Long id);

    Page<ContractResponse> findAll(Pageable pageable);

    Page<ContractResponse> findByEvent(Long eventId, Pageable pageable);

    ContractResponse update(Long id, ContractRequest request);

    ContractResponse updateStatus(Long id, ContractStatus status);

    void delete(Long id);
}
