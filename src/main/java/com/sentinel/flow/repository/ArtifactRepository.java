package com.sentinel.flow.repository;

import com.sentinel.flow.model.InspectionArtifact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtifactRepository extends JpaRepository<InspectionArtifact, Long> {
    // JpaRepository gives you save(), findAll(), and delete() for free!
}