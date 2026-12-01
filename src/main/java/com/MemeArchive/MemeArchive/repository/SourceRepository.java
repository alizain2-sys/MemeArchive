package com.MemeArchive.MemeArchive.repository;

import com.MemeArchive.MemeArchive.model.Source;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SourceRepository extends JpaRepository<Source, Long> {
    List<Source> findByMemeId(Long memeId);
}
