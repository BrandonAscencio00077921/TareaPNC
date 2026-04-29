package com.example.GameStore.repositories;

import com.example.GameStore.model.GameDetails;
import com.example.GameStore.model.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ReviewsRepository extends JpaRepository<Reviews, UUID> {
    List<Reviews> findAll();
    void deleteById(UUID id);
    Optional<Reviews> findById(UUID id);

}
