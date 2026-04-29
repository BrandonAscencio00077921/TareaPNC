package com.example.GameStore.repositories;

import com.example.GameStore.enums.Classification;
import com.example.GameStore.enums.Genre;
import com.example.GameStore.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//Capa de acceso de datos
@Repository
public interface GameRepository extends JpaRepository<Game, Integer> {
    boolean existsByNameIgnoreCase(String name);
    public List<Game> findByDev(String dev);
    public List<Game> findByDevAndClassification(String dev, Classification classification);
    List<Game> findByGenresContains(Genre genre);
    void deleteById(Integer id);
    Optional<Game> findById(Integer id);
}
