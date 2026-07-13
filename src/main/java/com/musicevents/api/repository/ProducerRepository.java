package com.musicevents.api.repository;

import com.musicevents.api.entity.Producer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProducerRepository extends JpaRepository<Producer, Long> {

    boolean existsByEmail(String email);

    boolean existsByCnpj(String cnpj);

    Optional<Producer> findByIdAndActiveTrue(Long id);

    Page<Producer> findAllByActiveTrue(Pageable pageable);

    @Query("""
            SELECT p FROM Producer p
            WHERE p.active = true
            AND (LOWER(p.name) LIKE LOWER(CONCAT('%', :search, '%'))
              OR LOWER(p.companyName) LIKE LOWER(CONCAT('%', :search, '%')))
            """)
    Page<Producer> searchProducers(@Param("search") String search, Pageable pageable);
}
