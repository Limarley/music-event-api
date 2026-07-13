package com.musicevents.api.repository;

import com.musicevents.api.entity.Venue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VenueRepository extends JpaRepository<Venue, Long> {

    Optional<Venue> findByIdAndActiveTrue(Long id);

    Page<Venue> findAllByActiveTrue(Pageable pageable);

    @Query("""
            SELECT v FROM Venue v
            WHERE v.active = true
            AND (LOWER(v.name) LIKE LOWER(CONCAT('%', :search, '%'))
              OR LOWER(v.city) LIKE LOWER(CONCAT('%', :search, '%'))
              OR LOWER(v.state) LIKE LOWER(CONCAT('%', :search, '%')))
            """)
    Page<Venue> searchVenues(@Param("search") String search, Pageable pageable);
}
