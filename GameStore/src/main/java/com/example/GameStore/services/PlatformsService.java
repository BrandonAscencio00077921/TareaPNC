package com.example.GameStore.services;

import com.example.GameStore.model.Platforms;
import com.example.GameStore.repositories.PlatformsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PlatformsService {

    @Autowired
    private PlatformsRepository platformsRepository;

    public Optional<Platforms> findById(UUID id){
        return platformsRepository.findById(id);
    }

    public List<Platforms> findAll(){
        return platformsRepository.findAll();
    }

    public void deleteById(UUID id){
        platformsRepository.deleteById(id);
    }

    public void createPlatform(Platforms platforms){
        platformsRepository.save(platforms);
    }

    public void updateById(UUID id, Platforms platforms){
        Platforms platformToUpdate = platformsRepository.findById(id).orElseThrow(() -> new RuntimeException("Plataforma no encontrada"));
        platformToUpdate.company = platforms.company;

        platformsRepository.save(platformToUpdate);
    }
}
