package com.musicevents.api.mapper;

import com.musicevents.api.dto.request.ContractRequest;
import com.musicevents.api.dto.response.ContractResponse;
import com.musicevents.api.entity.Artist;
import com.musicevents.api.entity.Band;
import com.musicevents.api.entity.Contract;
import com.musicevents.api.entity.Event;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;

@Component
public class ContractMapper {

    @NonNull
    public Contract toEntity(ContractRequest request, Event event, @Nullable Artist artist, @Nullable Band band) {
        return Contract.builder()
                .event(event)
                .artist(artist)
                .band(band)
                .fee(request.getFee())
                .notes(request.getNotes())
                .build();
    }

    @NonNull
    public ContractResponse toResponse(Contract contract) {
        Artist artist = contract.getArtist();
        Band band = contract.getBand();

        return ContractResponse.builder()
                .id(contract.getId())
                .status(contract.getStatus())
                .fee(contract.getFee())
                .notes(contract.getNotes())
                .eventId(contract.getEvent().getId())
                .eventName(contract.getEvent().getName())
                .artistId(artist != null ? artist.getId() : null)
                .artistName(artist != null ? artist.getName() : null)
                .bandId(band != null ? band.getId() : null)
                .bandName(band != null ? band.getName() : null)
                .active(contract.getActive())
                .createdAt(contract.getCreatedAt())
                .updatedAt(contract.getUpdatedAt())
                .build();
    }

    public void updateEntity(Contract contract, ContractRequest request, Event event,
            @Nullable Artist artist, @Nullable Band band) {
        contract.setEvent(event);
        contract.setArtist(artist);
        contract.setBand(band);
        contract.setFee(request.getFee());
        contract.setNotes(request.getNotes());
    }
}
