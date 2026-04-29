package com.example.GameStore.controllers;

import com.example.GameStore.model.GameDetails;
import com.example.GameStore.model.Platforms;
import com.example.GameStore.services.GameDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController()
@RequestMapping("game_details")
public class GameDetailsController {

    @Autowired
    GameDetailsService gameDetailsService;

    @GetMapping
    public ResponseEntity<List<GameDetails>> getAll(){
        return ResponseEntity.ok(gameDetailsService.findAll());
    }

    @PostMapping
    public ResponseEntity<Void> save(@RequestBody GameDetails gameDetails){
        try {
            gameDetailsService.createGameDetails(gameDetails);
            return ResponseEntity.ok().build();
        }catch (Exception e){return ResponseEntity.badRequest().build();}
    }

    @GetMapping("/id")
    public ResponseEntity<Optional<GameDetails>> getByUUID(@RequestParam UUID id){
        return ResponseEntity.ok(gameDetailsService.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id){
        gameDetailsService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable UUID id, @RequestBody GameDetails gameDetails){
        gameDetailsService.updateById(id, gameDetails);
        return ResponseEntity.ok().build();
    }
}
