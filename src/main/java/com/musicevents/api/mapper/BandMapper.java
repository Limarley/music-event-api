package com.musicevents.api.mapper;

import com.musicevents.api.dto.request.BandRequest;
import com.musicevents.api.dto.response.BandResponse;
import com.musicevents.api.entity.Band;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

@Component
public class BandMapper {

    @NonNull
    public Band toEntity(BandRequest request) {
        return Band.builder()
                .name(request.getName())
                .genre(request.getGenre())
                .formationYear(request.getFormationYear())
                .bio(request.getBio())
                .email(request.getEmail())
                .phone(request.getPhone())
                .feePerShow(request.getFeePerShow())
                .build();
    }

    @NonNull
    public BandResponse toResponse(Band band) {
        return BandResponse.builder()
                .id(band.getId())
                .name(band.getName())
                .genre(band.getGenre())
                .formationYear(band.getFormationYear())
                .bio(band.getBio())
                .email(band.getEmail())
                .phone(band.getPhone())
                .feePerShow(band.getFeePerShow())
                .active(band.getActive())
                .createdAt(band.getCreatedAt())
                .updatedAt(band.getUpdatedAt())
                .build();
    }

    public void updateEntity(Band band, BandRequest request) {
        band.setName(request.getName());
        band.setGenre(request.getGenre());
        band.setFormationYear(request.getFormationYear());
        band.setBio(request.getBio());
        band.setEmail(request.getEmail());
        band.setPhone(request.getPhone());
        band.setFeePerShow(request.getFeePerShow());
    }
}
