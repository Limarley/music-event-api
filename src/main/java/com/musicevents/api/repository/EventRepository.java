package com.musicevents.api.repository;

import com.musicevents.api.entity.Event;
import com.musicevents.api.entity.EventStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, Long> {

    Optional<Event> findByIdAndActiveTrue(Long id);

    Page<Event> findAllByActiveTrue(Pageable pageable);

    Page<Event> findAllByActiveTrueAndStatus(EventStatus status, Pageable pageable);

    @Query("""
            SELECT e FROM Event e
            WHERE e.active = true
            AND (
                LOWER(e.name) LIKE LOWER(CONCAT('%', :search, '%'))
                OR LOWER(e.venue.city) LIKE LOWER(CONCAT('%', :search, '%'))
                OR LOWER(e.producer.name) LIKE LOWER(CONCAT('%', :search, '%'))
            )
            """)
    Page<Event> searchEvents(@Param("search") String search, Pageable pageable);
}
