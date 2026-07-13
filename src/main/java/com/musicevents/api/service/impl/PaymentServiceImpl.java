package com.musicevents.api.service.impl;

import com.musicevents.api.dto.request.PaymentRequest;
import com.musicevents.api.dto.response.PaymentResponse;
import com.musicevents.api.entity.Contract;
import com.musicevents.api.entity.Payment;
import com.musicevents.api.entity.PaymentStatus;
import com.musicevents.api.exception.ResourceNotFoundException;
import com.musicevents.api.mapper.PaymentMapper;
import com.musicevents.api.repository.ContractRepository;
import com.musicevents.api.repository.PaymentRepository;
import com.musicevents.api.service.PaymentService;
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
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final ContractRepository contractRepository;
    private final PaymentMapper paymentMapper;

    @Override
    @Transactional
    public PaymentResponse create(PaymentRequest request) {
        Contract contract = contractRepository.findByIdAndActiveTrue(request.getContractId())
                .orElseThrow(() -> new ResourceNotFoundException("Contract", request.getContractId()));

        Payment saved = paymentRepository.save(paymentMapper.toEntity(request, contract));
        log.info("Payment created with id: {}", saved.getId());
        return paymentMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentResponse findById(Long id) {
        return paymentRepository.findByIdAndActiveTrue(id)
                .map(paymentMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Payment", id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PaymentResponse> findAll(Pageable pageable) {
        return paymentRepository.findAllByActiveTrue(pageable)
                .map(paymentMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PaymentResponse> findByContract(Long contractId, Pageable pageable) {
        return paymentRepository.findAllByActiveTrueAndContractId(contractId, pageable)
                .map(paymentMapper::toResponse);
    }

    @Override
    @Transactional
    public PaymentResponse update(Long id, PaymentRequest request) {
        Payment payment = paymentRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment", id));

        Contract contract = contractRepository.findByIdAndActiveTrue(request.getContractId())
                .orElseThrow(() -> new ResourceNotFoundException("Contract", request.getContractId()));

        paymentMapper.updateEntity(payment, request, contract);
        Payment updated = paymentRepository.save(payment);
        log.info("Payment updated with id: {}", updated.getId());
        return paymentMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public PaymentResponse updateStatus(Long id, PaymentStatus status) {
        Payment payment = paymentRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment", id));
        payment.setStatus(status);
        Payment updated = paymentRepository.save(payment);
        log.info("Payment {} status changed to {}", id, status);
        return paymentMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Payment payment = paymentRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment", id));
        payment.setActive(false);
        paymentRepository.save(payment);
        log.info("Payment soft-deleted with id: {}", id);
    }
}
