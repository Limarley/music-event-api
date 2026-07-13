package com.musicevents.api.mapper;

import com.musicevents.api.dto.request.ArtistRequest;
import com.musicevents.api.dto.response.ArtistResponse;
import com.musicevents.api.entity.Artist;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

@Component
public class ArtistMapper {

    @NonNull
    public Artist toEntity(@NonNull ArtistRequest request) {
        return Artist.builder()
                .name(request.getName())
                .stageName(request.getStageName())
                .genre(request.getGenre())
                .bio(request.getBio())
                .email(request.getEmail())
                .phone(request.getPhone())
                .feePerShow(request.getFeePerShow())
                .build();
    }

    public ArtistResponse toResponse(Artist artist) {
        return ArtistResponse.builder()
                .id(artist.getId())
                .name(artist.getName())
                .stageName(artist.getStageName())
                .genre(artist.getGenre())
                .bio(artist.getBio())
                .email(artist.getEmail())
                .phone(artist.getPhone())
                .feePerShow(artist.getFeePerShow())
                .active(artist.getActive())
                .createdAt(artist.getCreatedAt())
                .updatedAt(artist.getUpdatedAt())
                .build();
    }

    public void updateEntity(Artist artist, ArtistRequest request) {
        artist.setName(request.getName());
        artist.setStageName(request.getStageName());
        artist.setGenre(request.getGenre());
        artist.setBio(request.getBio());
        artist.setEmail(request.getEmail());
        artist.setPhone(request.getPhone());
        artist.setFeePerShow(request.getFeePerShow());
    }
}
