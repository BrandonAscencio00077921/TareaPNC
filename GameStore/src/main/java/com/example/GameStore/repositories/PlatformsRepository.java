package com.example.GameStore.repositories;

import com.example.GameStore.model.Game;
import com.example.GameStore.model.Platforms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PlatformsRepository extends JpaRepository<Platforms, UUID> {
    List<Platforms> findAll();
    void deleteById(UUID id);
    Optional<Platforms> findById(UUID id);
}
