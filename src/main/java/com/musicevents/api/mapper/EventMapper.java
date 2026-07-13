package com.musicevents.api.mapper;

import com.musicevents.api.dto.request.EventRequest;
import com.musicevents.api.dto.response.EventResponse;
import com.musicevents.api.entity.Event;
import com.musicevents.api.entity.Producer;
import com.musicevents.api.entity.Venue;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

@Component
public class EventMapper {

    @NonNull
    public Event toEntity(EventRequest request, Venue venue, Producer producer) {
        return Event.builder()
                .name(request.getName())
                .description(request.getDescription())
                .eventDate(request.getEventDate())
                .ticketPrice(request.getTicketPrice())
                .totalTickets(request.getTotalTickets())
                .venue(venue)
                .producer(producer)
                .build();
    }

    @NonNull
    public EventResponse toResponse(Event event) {
        return EventResponse.builder()
                .id(event.getId())
                .name(event.getName())
                .description(event.getDescription())
                .eventDate(event.getEventDate())
                .status(event.getStatus())
                .ticketPrice(event.getTicketPrice())
                .totalTickets(event.getTotalTickets())
                .venueId(event.getVenue().getId())
                .venueName(event.getVenue().getName())
                .venueCity(event.getVenue().getCity())
                .producerId(event.getProducer().getId())
                .producerName(event.getProducer().getName())
                .active(event.getActive())
                .createdAt(event.getCreatedAt())
                .updatedAt(event.getUpdatedAt())
                .build();
    }

    public void updateEntity(Event event, EventRequest request, Venue venue, Producer producer) {
        event.setName(request.getName());
        event.setDescription(request.getDescription());
        event.setEventDate(request.getEventDate());
        event.setTicketPrice(request.getTicketPrice());
        event.setTotalTickets(request.getTotalTickets());
        event.setVenue(venue);
        event.setProducer(producer);
    }
}
