package com.MemeArchive.MemeArchive.service;

import com.MemeArchive.MemeArchive.model.Meme;
import com.MemeArchive.MemeArchive.model.User;
import com.MemeArchive.MemeArchive.model.UserFavourite;
import com.MemeArchive.MemeArchive.repository.MemeRepository;
import com.MemeArchive.MemeArchive.repository.UserFavouriteRepository;
import com.MemeArchive.MemeArchive.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FavouriteService {

    private final UserFavouriteRepository favouriteRepository;
    private final UserRepository userRepository;
    private final MemeRepository memeRepository;

    public FavouriteService(
            UserFavouriteRepository favouriteRepository,
            UserRepository userRepository,
            MemeRepository memeRepository
    ) {
        this.favouriteRepository = favouriteRepository;
        this.userRepository = userRepository;
        this.memeRepository = memeRepository;
    }

    public List<UserFavourite> getUserFavourites(Long userId) {
        return favouriteRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    @Transactional
    public UserFavourite addFavourite(Long userId, Long memeId) {
        if (favouriteRepository.existsByUserIdAndMemeId(userId, memeId)) {
            return favouriteRepository.findByUserIdAndMemeId(userId, memeId).orElseThrow();
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + userId));
        Meme meme = memeRepository.findById(memeId)
                .orElseThrow(() -> new IllegalArgumentException("Meme not found with ID: " + memeId));

        return favouriteRepository.save(new UserFavourite(user, meme));
    }

    @Transactional
    public void removeFavourite(Long userId, Long memeId) {
        favouriteRepository.findByUserIdAndMemeId(userId, memeId)
                .ifPresent(favouriteRepository::delete);
    }
}
