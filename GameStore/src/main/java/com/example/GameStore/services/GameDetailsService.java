package com.example.GameStore.services;

import com.example.GameStore.model.GameDetails;
import com.example.GameStore.model.Platforms;
import com.example.GameStore.repositories.GameDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class GameDetailsService {

    @Autowired
    GameDetailsRepository gameDetailsRepository;

    public Optional<GameDetails> findById(UUID id){
        return gameDetailsRepository.findById(id);
    }

    public List<GameDetails> findAll(){
        return gameDetailsRepository.findAll();
    }

    public void deleteById(UUID id){
        gameDetailsRepository.deleteById(id);
    }

    public void createGameDetails(GameDetails gameDetails){
        gameDetailsRepository.save(gameDetails);
    }

    public void updateById(UUID id, GameDetails gameDetails){
        GameDetails gameDetailsToUpdate = gameDetailsRepository.findById(id).orElseThrow(() -> new RuntimeException("Detalle no encontrado"));
        gameDetailsToUpdate.about = gameDetails.about;
        gameDetailsToUpdate.publishYear = gameDetails.publishYear;

        gameDetailsRepository.save(gameDetailsToUpdate);
    }
}
