package com.skillproof.backend.repository.repository;

import com.skillproof.backend.repository.entity.RepositoryFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepositoryFileRepository extends JpaRepository<RepositoryFile, Long> {
    List<RepositoryFile> findByRepositoryId(Long repositoryId);
}