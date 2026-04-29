package com.example.GameStore.services;

import com.example.GameStore.model.Game;
import com.example.GameStore.model.GameDetails;
import com.example.GameStore.model.Reviews;
import com.example.GameStore.repositories.GameDetailsRepository;
import com.example.GameStore.repositories.GameRepository;
import com.example.GameStore.repositories.ReviewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ReviewsService {

    @Autowired
    ReviewsRepository reviewsRepository;
    @Autowired
    GameRepository  gameRepository;

    public Optional<Reviews> findById(UUID id){
        return reviewsRepository.findById(id);
    }

    public List<Reviews> findAll(){
        return reviewsRepository.findAll();
    }

    public void deleteById(UUID id){
        reviewsRepository.deleteById(id);
    }

    public void createReviews(Integer gameId, Reviews reviews){
        Optional<Game> game = gameRepository.findById(gameId);
        reviews.setGame(game);
        reviewsRepository.save(reviews);
    }

    public void updateById(UUID id, Reviews reviews){
        Reviews reviewsToUpdate = reviewsRepository.findById(id).orElseThrow(() -> new RuntimeException("Detalle no encontrado"));
        reviewsToUpdate.rating = reviews.rating;
        reviewsToUpdate.comment = reviews.comment;

        reviewsRepository.save(reviewsToUpdate);
    }
}
