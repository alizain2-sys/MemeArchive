package com.MemeArchive.MemeArchive.controller;

import com.MemeArchive.MemeArchive.model.Meme;
import com.MemeArchive.MemeArchive.model.User;
import com.MemeArchive.MemeArchive.model.UserFavourite;
import com.MemeArchive.MemeArchive.repository.MemeRepository;
import com.MemeArchive.MemeArchive.repository.UserFavouriteRepository;
import com.MemeArchive.MemeArchive.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/favourites")
@CrossOrigin(origins = "*")
public class FavouriteController {

    private final UserFavouriteRepository favouriteRepository;
    private final UserRepository userRepository;
    private final MemeRepository memeRepository;

    public FavouriteController(UserFavouriteRepository favouriteRepository,
                               UserRepository userRepository,
                               MemeRepository memeRepository) {
        this.favouriteRepository = favouriteRepository;
        this.userRepository = userRepository;
        this.memeRepository = memeRepository;
    }

    private User resolveCurrentUser(Authentication auth) {
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
            return null;
        }
        String name = auth.getName();
        return userRepository.findAll().stream()
                .filter(u -> name.equalsIgnoreCase(u.getUsername()) || name.equalsIgnoreCase(u.getEmail()))
                .findFirst()
                .orElse(null);
    }

    @GetMapping("/counts")
    @SuppressWarnings("rawtypes")
    public ResponseEntity getFavouriteCounts() {
        Map<Long, Long> counts = new HashMap<>();
        for (Meme m : memeRepository.findAll()) {
            counts.put(m.getId(), favouriteRepository.countByMemeId(m.getId()));
        }
        return ResponseEntity.ok(counts);
    }

    @GetMapping
    @SuppressWarnings("rawtypes")
    public ResponseEntity getUserFavourites(Authentication auth) {
        User user = resolveCurrentUser(auth);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Please log in to view saved specimens."));
        }

        List<UserFavourite> favs = favouriteRepository.findByUserIdOrderByCreatedAtDesc(user.getId());
        List<Long> memeIds = favs.stream().map(f -> f.getMeme().getId()).toList();
        List<Meme> memes = favs.stream().map(UserFavourite::getMeme).toList();

        return ResponseEntity.ok(Map.of(
                "memeIds", memeIds,
                "memes", memes
        ));
    }

    @PostMapping("/{memeId}/toggle")
    @SuppressWarnings("rawtypes")
    public ResponseEntity toggleFavourite(@PathVariable Long memeId, Authentication auth) {
        User user = resolveCurrentUser(auth);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Please log in to bookmark specimens."));
        }

        Optional<Meme> memeOpt = memeRepository.findById(memeId);
        if (memeOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Specimen not found."));
        }

        Meme meme = memeOpt.get();
        Optional<UserFavourite> existing = favouriteRepository.findByUserIdAndMemeId(user.getId(), memeId);

        boolean liked;
        if (existing.isPresent()) {
            favouriteRepository.delete(existing.get());
            liked = false;
        } else {
            UserFavourite fav = new UserFavourite(user, meme);
            favouriteRepository.save(fav);
            liked = true;
        }

        long totalCount = favouriteRepository.countByMemeId(memeId);

        return ResponseEntity.ok(Map.of(
                "liked", liked,
                "favourites", totalCount,
                "memeId", memeId
        ));
    }
}