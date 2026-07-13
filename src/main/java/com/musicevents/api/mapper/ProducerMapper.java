package com.musicevents.api.mapper;

import com.musicevents.api.dto.request.ProducerRequest;
import com.musicevents.api.dto.response.ProducerResponse;
import com.musicevents.api.entity.Producer;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

@Component
public class ProducerMapper {

    @NonNull
    public Producer toEntity(ProducerRequest request) {
        return Producer.builder()
                .name(request.getName())
                .companyName(request.getCompanyName())
                .cnpj(request.getCnpj())
                .email(request.getEmail())
                .phone(request.getPhone())
                .bio(request.getBio())
                .build();
    }

    @NonNull
    public ProducerResponse toResponse(Producer producer) {
        return ProducerResponse.builder()
                .id(producer.getId())
                .name(producer.getName())
                .companyName(producer.getCompanyName())
                .cnpj(producer.getCnpj())
                .email(producer.getEmail())
                .phone(producer.getPhone())
                .bio(producer.getBio())
                .active(producer.getActive())
                .createdAt(producer.getCreatedAt())
                .updatedAt(producer.getUpdatedAt())
                .build();
    }

    public void updateEntity(Producer producer, ProducerRequest request) {
        producer.setName(request.getName());
        producer.setCompanyName(request.getCompanyName());
        producer.setCnpj(request.getCnpj());
        producer.setEmail(request.getEmail());
        producer.setPhone(request.getPhone());
        producer.setBio(request.getBio());
    }
}
