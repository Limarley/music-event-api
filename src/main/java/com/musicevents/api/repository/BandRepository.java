package com.musicevents.api.repository;

import com.musicevents.api.entity.Band;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BandRepository extends JpaRepository<Band, Long> {

    boolean existsByEmail(String email);

    Optional<Band> findByIdAndActiveTrue(Long id);

    Page<Band> findAllByActiveTrue(Pageable pageable);

    @Query("""
            SELECT b FROM Band b
            WHERE b.active = true
            AND (LOWER(b.name) LIKE LOWER(CONCAT('%', :search, '%'))
              OR LOWER(b.genre) LIKE LOWER(CONCAT('%', :search, '%')))
            """)
    Page<Band> searchBands(@Param("search") String search, Pageable pageable);
}
