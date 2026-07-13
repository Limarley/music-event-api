package com.musicevents.api.service.impl;

import com.musicevents.api.dto.request.EventRequest;
import com.musicevents.api.dto.response.EventResponse;
import com.musicevents.api.entity.Event;
import com.musicevents.api.entity.EventStatus;
import com.musicevents.api.entity.Producer;
import com.musicevents.api.entity.Venue;
import com.musicevents.api.exception.ResourceNotFoundException;
import com.musicevents.api.mapper.EventMapper;
import com.musicevents.api.repository.EventRepository;
import com.musicevents.api.repository.ProducerRepository;
import com.musicevents.api.repository.VenueRepository;
import com.musicevents.api.service.EventService;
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
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;
    private final ProducerRepository producerRepository;
    private final EventMapper eventMapper;

    @Override
    @Transactional
    public EventResponse create(EventRequest request) {
        Venue venue = venueRepository.findByIdAndActiveTrue(request.getVenueId())
                .orElseThrow(() -> new ResourceNotFoundException("Venue", request.getVenueId()));
        Producer producer = producerRepository.findByIdAndActiveTrue(request.getProducerId())
                .orElseThrow(() -> new ResourceNotFoundException("Producer", request.getProducerId()));

        Event saved = eventRepository.save(eventMapper.toEntity(request, venue, producer));
        log.info("Event created with id: {}", saved.getId());
        return eventMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public EventResponse findById(Long id) {
        return eventRepository.findByIdAndActiveTrue(id)
                .map(eventMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Event", id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EventResponse> findAll(Pageable pageable) {
        return eventRepository.findAllByActiveTrue(pageable)
                .map(eventMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EventResponse> findByStatus(EventStatus status, Pageable pageable) {
        return eventRepository.findAllByActiveTrueAndStatus(status, pageable)
                .map(eventMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EventResponse> search(String query, Pageable pageable) {
        return eventRepository.searchEvents(query, pageable)
                .map(eventMapper::toResponse);
    }

    @Override
    @Transactional
    public EventResponse update(Long id, EventRequest request) {
        Event event = eventRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event", id));

        Venue venue = venueRepository.findByIdAndActiveTrue(request.getVenueId())
                .orElseThrow(() -> new ResourceNotFoundException("Venue", request.getVenueId()));
        Producer producer = producerRepository.findByIdAndActiveTrue(request.getProducerId())
                .orElseThrow(() -> new ResourceNotFoundException("Producer", request.getProducerId()));

        eventMapper.updateEntity(event, request, venue, producer);
        Event updated = eventRepository.save(event);
        log.info("Event updated with id: {}", updated.getId());
        return eventMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public EventResponse updateStatus(Long id, EventStatus status) {
        Event event = eventRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event", id));
        event.setStatus(status);
        Event updated = eventRepository.save(event);
        log.info("Event {} status changed to {}", id, status);
        return eventMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Event event = eventRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event", id));
        event.setActive(false);
        eventRepository.save(event);
        log.info("Event soft-deleted with id: {}", id);
    }
}
