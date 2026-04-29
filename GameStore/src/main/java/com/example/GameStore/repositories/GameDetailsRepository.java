package com.example.GameStore.repositories;

import com.example.GameStore.model.GameDetails;
import com.example.GameStore.model.Platforms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface GameDetailsRepository extends JpaRepository<GameDetails, UUID> {
    List<GameDetails> findAll();
    void deleteById(UUID id);
    Optional<GameDetails> findById(UUID id);
}