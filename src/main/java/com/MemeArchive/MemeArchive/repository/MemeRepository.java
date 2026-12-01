package com.MemeArchive.MemeArchive.repository;

import com.MemeArchive.MemeArchive.model.Meme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MemeRepository extends JpaRepository<Meme, Long> {

    Optional<Meme> findByCatalogId(String catalogId);

    List<Meme> findByFeaturedTrueOrderByFirstDocumentedYearAsc();

    List<Meme> findAllByOrderByFirstDocumentedYearAsc();

    List<Meme> findByCategoryIdOrderByFirstDocumentedYearAsc(Long categoryId);

    @Query("""
        SELECT m FROM Meme m
        WHERE (:categoryId IS NULL OR m.category.id = :categoryId)
          AND (:era IS NULL OR :era = '' OR LOWER(m.era) LIKE LOWER(CONCAT('%', :era, '%')))
          AND (:keyword IS NULL OR :keyword = ''
               OR LOWER(m.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(m.origin) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(m.meaning) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(m.tags) LIKE LOWER(CONCAT('%', :keyword, '%')))
        ORDER BY m.firstDocumentedYear ASC
    """)
    List<Meme> searchMemes(
            @Param("keyword") String keyword,
            @Param("categoryId") Long categoryId,
            @Param("era") String era
    );
}
