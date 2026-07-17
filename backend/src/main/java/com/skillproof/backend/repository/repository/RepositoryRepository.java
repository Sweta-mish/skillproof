package com.skillproof.backend.repository.repository;

import com.skillproof.backend.repository.entity.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepositoryRepository extends JpaRepository<Repository, Long> {
    List<Repository> findByUserIdOrderByConnectedAtDesc(Long userId);
}