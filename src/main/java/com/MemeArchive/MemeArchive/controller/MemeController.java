package com.MemeArchive.MemeArchive.controller;

import com.MemeArchive.MemeArchive.model.Meme;
import com.MemeArchive.MemeArchive.model.Source;
import com.MemeArchive.MemeArchive.service.MemeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/memes")
@CrossOrigin(origins = "*")
public class MemeController {

    private final MemeService memeService;

    public MemeController(MemeService memeService) {
        this.memeService = memeService;
    }

    @GetMapping
    public ResponseEntity<List<Meme>> getMemes(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String era
    ) {
        boolean hasFilter = (keyword != null && !keyword.isBlank())
                || categoryId != null
                || (era != null && !era.isBlank());

        if (hasFilter) {
            return ResponseEntity.ok(memeService.searchMemes(keyword, categoryId, era));
        }
        return ResponseEntity.ok(memeService.getAllMemes());
    }

    @GetMapping("/featured")
    public ResponseEntity<List<Meme>> getFeaturedMemes() {
        return ResponseEntity.ok(memeService.getFeaturedMemes());
    }

    @GetMapping("/timeline")
    public ResponseEntity<List<Meme>> getTimelineMemes() {
        return ResponseEntity.ok(memeService.getChronologicalTimeline());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Meme> getMemeById(@PathVariable Long id) {
        return ResponseEntity.ok(memeService.getMemeById(id));
    }

    @PostMapping
    public ResponseEntity<Meme> createMeme(
            @Valid @RequestBody Meme meme,
            @RequestParam(required = false) Long categoryId
    ) {
        Long resolvedCategoryId = categoryId != null
                ? categoryId
                : (meme.getCategory() != null ? meme.getCategory().getId() : null);

        Meme saved = memeService.createMeme(meme, resolvedCategoryId);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Meme> updateMeme(
            @PathVariable Long id,
            @Valid @RequestBody Meme updatedMeme,
            @RequestParam(required = false) Long categoryId
    ) {
        Long resolvedCategoryId = categoryId != null
                ? categoryId
                : (updatedMeme.getCategory() != null ? updatedMeme.getCategory().getId() : null);

        return ResponseEntity.ok(memeService.updateMeme(id, updatedMeme, resolvedCategoryId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteMeme(@PathVariable Long id) {
        memeService.deleteMeme(id);
        return ResponseEntity.ok(Map.of("message", "Meme deleted successfully", "id", String.valueOf(id)));
    }

    @PostMapping("/{id}/sources")
    public ResponseEntity<Source> addSourceToMeme(
            @PathVariable Long id,
            @Valid @RequestBody Source source
    ) {
        Source saved = memeService.addSourceToMeme(id, source);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
