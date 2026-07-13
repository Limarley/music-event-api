package com.musicevents.api.repository;

import com.musicevents.api.entity.Contract;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContractRepository extends JpaRepository<Contract, Long> {

    Optional<Contract> findByIdAndActiveTrue(Long id);

    Page<Contract> findAllByActiveTrue(Pageable pageable);

    Page<Contract> findAllByActiveTrueAndEventId(Long eventId, Pageable pageable);
}
