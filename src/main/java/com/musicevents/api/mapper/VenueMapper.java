package com.musicevents.api.mapper;

import com.musicevents.api.dto.request.VenueRequest;
import com.musicevents.api.dto.response.VenueResponse;
import com.musicevents.api.entity.Venue;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

@Component
public class VenueMapper {

    @NonNull
    public Venue toEntity(VenueRequest request) {
        return Venue.builder()
                .name(request.getName())
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState().toUpperCase())
                .capacity(request.getCapacity())
                .phone(request.getPhone())
                .build();
    }

    @NonNull
    public VenueResponse toResponse(Venue venue) {
        return VenueResponse.builder()
                .id(venue.getId())
                .name(venue.getName())
                .address(venue.getAddress())
                .city(venue.getCity())
                .state(venue.getState())
                .capacity(venue.getCapacity())
                .phone(venue.getPhone())
                .active(venue.getActive())
                .createdAt(venue.getCreatedAt())
                .updatedAt(venue.getUpdatedAt())
                .build();
    }

    public void updateEntity(Venue venue, VenueRequest request) {
        venue.setName(request.getName());
        venue.setAddress(request.getAddress());
        venue.setCity(request.getCity());
        venue.setState(request.getState().toUpperCase());
        venue.setCapacity(request.getCapacity());
        venue.setPhone(request.getPhone());
    }
}
