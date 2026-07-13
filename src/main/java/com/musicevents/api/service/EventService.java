package com.musicevents.api.service;

import com.musicevents.api.dto.request.EventRequest;
import com.musicevents.api.dto.response.EventResponse;
import com.musicevents.api.entity.EventStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EventService {

    EventResponse create(EventRequest request);

    EventResponse findById(Long id);

    Page<EventResponse> findAll(Pageable pageable);

    Page<EventResponse> findByStatus(EventStatus status, Pageable pageable);

    Page<EventResponse> search(String query, Pageable pageable);

    EventResponse update(Long id, EventRequest request);

    EventResponse updateStatus(Long id, EventStatus status);

    void delete(Long id);
}
