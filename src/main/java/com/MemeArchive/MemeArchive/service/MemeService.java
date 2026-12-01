package com.MemeArchive.MemeArchive.service;

import com.MemeArchive.MemeArchive.model.Category;
import com.MemeArchive.MemeArchive.model.Meme;
import com.MemeArchive.MemeArchive.model.Source;
import com.MemeArchive.MemeArchive.repository.CategoryRepository;
import com.MemeArchive.MemeArchive.repository.MemeRepository;
import com.MemeArchive.MemeArchive.repository.SourceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MemeService {

    private final MemeRepository memeRepository;
    private final CategoryRepository categoryRepository;
    private final SourceRepository sourceRepository;

    public MemeService(
            MemeRepository memeRepository,
            CategoryRepository categoryRepository,
            SourceRepository sourceRepository
    ) {
        this.memeRepository = memeRepository;
        this.categoryRepository = categoryRepository;
        this.sourceRepository = sourceRepository;
    }

    public List<Meme> getAllMemes() {
        return memeRepository.findAllByOrderByFirstDocumentedYearAsc();
    }

    public List<Meme> getFeaturedMemes() {
        return memeRepository.findByFeaturedTrueOrderByFirstDocumentedYearAsc();
    }

    public List<Meme> getChronologicalTimeline() {
        return memeRepository.findAllByOrderByFirstDocumentedYearAsc();
    }

    public List<Meme> searchMemes(String keyword, Long categoryId, String era) {
        return memeRepository.searchMemes(keyword, categoryId, era);
    }

    public Meme getMemeById(Long id) {
        return memeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Meme not found with ID: " + id));
    }

    @Transactional
    public Meme createMeme(Meme meme, Long categoryId) {
        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new IllegalArgumentException("Category not found with ID: " + categoryId));
            meme.setCategory(category);
        }
        if (meme.getSources() != null) {
            for (Source source : meme.getSources()) {
                source.setMeme(meme);
            }
        }
        return memeRepository.save(meme);
    }

    @Transactional
    public Meme updateMeme(Long id, Meme updated, Long categoryId) {
        Meme existing = getMemeById(id);
        existing.setCatalogId(updated.getCatalogId());
        existing.setName(updated.getName());
        existing.setEra(updated.getEra());
        existing.setImageUrl(updated.getImageUrl());
        existing.setSpecimenNote(updated.getSpecimenNote());
        existing.setOrigin(updated.getOrigin());
        existing.setMeaning(updated.getMeaning());
        existing.setFirstDocumentedYear(updated.getFirstDocumentedYear());
        existing.setPopularizationYear(updated.getPopularizationYear());
        existing.setFeatured(updated.getFeatured() != null ? updated.getFeatured() : existing.getFeatured());
        existing.setTags(updated.getTags());

        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new IllegalArgumentException("Category not found with ID: " + categoryId));
            existing.setCategory(category);
        }
        return memeRepository.save(existing);
    }

    @Transactional
    public void deleteMeme(Long id) {
        if (!memeRepository.existsById(id)) {
            throw new IllegalArgumentException("Meme not found with ID: " + id);
        }
        memeRepository.deleteById(id);
    }

    @Transactional
    public Source addSourceToMeme(Long memeId, Source source) {
        Meme meme = getMemeById(memeId);
        source.setMeme(meme);
        return sourceRepository.save(source);
    }
}
