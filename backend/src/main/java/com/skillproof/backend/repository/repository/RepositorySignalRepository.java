package com.skillproof.backend.repository.repository;

import com.skillproof.backend.repository.entity.RepositorySignal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepositorySignalRepository extends JpaRepository<RepositorySignal, Long> {
    List<RepositorySignal> findByRepositoryId(Long repositoryId);
}