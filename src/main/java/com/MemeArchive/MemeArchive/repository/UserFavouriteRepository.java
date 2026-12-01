package com.MemeArchive.MemeArchive.repository;

import com.MemeArchive.MemeArchive.model.UserFavourite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserFavouriteRepository extends JpaRepository<UserFavourite, Long> {
    List<UserFavourite> findByUserIdOrderByCreatedAtDesc(Long userId);
    Optional<UserFavourite> findByUserIdAndMemeId(Long userId, Long memeId);
    boolean existsByUserIdAndMemeId(Long userId, Long memeId);
    long countByMemeId(Long memeId);
}
