package com.example.GameStore.controllers;

import com.example.GameStore.model.GameDetails;
import com.example.GameStore.model.Reviews;
import com.example.GameStore.services.GameDetailsService;
import com.example.GameStore.services.ReviewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController()
@RequestMapping("reviews")
public class ReviewsController {

    @Autowired
    ReviewsService reviewsService;

    @GetMapping
    public ResponseEntity<List<Reviews>> getAll(){
        return ResponseEntity.ok(reviewsService.findAll());
    }

    @PostMapping("/{gameId}")
    public ResponseEntity<Void> save(@PathVariable Integer gameId, @RequestBody Reviews reviews){
        try{reviewsService.createReviews(gameId, reviews);
        return ResponseEntity.ok().build();
        }catch (Exception e){return ResponseEntity.badRequest().build();}
    }

    @GetMapping("/id")
    public ResponseEntity<Optional<Reviews>> getByUUID(@RequestParam UUID id){
        return ResponseEntity.ok(reviewsService.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id){
        reviewsService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable UUID id, @RequestBody Reviews reviews){
        reviewsService.updateById(id, reviews);
        return ResponseEntity.ok().build();
    }
}
