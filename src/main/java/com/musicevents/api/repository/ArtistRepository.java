package com.musicevents.api.repository;

import com.musicevents.api.entity.Artist;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ArtistRepository extends JpaRepository<Artist, Long> {

    boolean existsByEmail(String email);

    Optional<Artist> findByIdAndActiveTrue(Long id);

    Page<Artist> findAllByActiveTrue(Pageable pageable);

    @Query("""
            SELECT a FROM Artist a
            WHERE a.active = true
            AND (LOWER(a.name) LIKE LOWER(CONCAT('%', :search, '%'))
              OR LOWER(a.stageName) LIKE LOWER(CONCAT('%', :search, '%'))
              OR LOWER(a.genre) LIKE LOWER(CONCAT('%', :search, '%')))
            """)
    Page<Artist> searchArtists(@Param("search") String search, Pageable pageable);
}
