package com.example.GameStore.services;

import com.example.GameStore.enums.Classification;
import com.example.GameStore.enums.Genre;
import com.example.GameStore.model.Game;
import com.example.GameStore.model.GameDetails;
import com.example.GameStore.model.Platforms;
import com.example.GameStore.repositories.GameDetailsRepository;
import com.example.GameStore.repositories.GameRepository;
import com.example.GameStore.repositories.PlatformsRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Year;
import java.util.List;

@Service
public class GameService {

    @Autowired
    private GameRepository gameRepository;
    @Autowired
    private PlatformsRepository platformsRepository;
    @Autowired
    private GameDetailsRepository gameDetailsRepository;

    //Lista de todos los juegos
    public List<Game> getAll(){
        return gameRepository.findAll();
    }

    //Crear un juego
    /*
    * Juegos de igual nombre no pueden existir
    * Deben de tener una plataforma como minimo
    * El detalle es opcional, pero si se pone el año
      de publicacion debe estar entre 1975 y el actual
    *
    * */
    @Transactional
    public void createGame(Game game) {

        if (game == null || game.platformIds == null) {
            throw new IllegalArgumentException();
        }

        //Cargar platforms EXISTENTES (managed)
        List<Platforms> platforms =
                platformsRepository.findAllById(game.platformIds);

        if (platforms.size() != game.platformIds.size()) {
            throw new IllegalArgumentException();
        }

        //Asociarlas
        game.platforms.clear();
        game.platforms.addAll(platforms);


// --- GameDetails (opcional) ---
        if (game.getGameDetails() != null) {

            GameDetails details = game.getGameDetails();

            int currentYear = Year.now().getValue();

            if (details.publishYear < 1975 || details.publishYear > currentYear) {
                throw new RuntimeException();
            }

            // Relación bidireccional
            details.setGame(game);
        }

// Clasificacion que no puede estar en Nintendo
        if (game.classification == Classification.M) {

            boolean hasNintendoPlatform = platforms.stream()
                    .anyMatch(p -> "Nintendo".equalsIgnoreCase(p.company));

            if (hasNintendoPlatform) {
                // No se permite M en Nintendo
                throw new RuntimeException();
            }
        }

        //Guardar game
        gameRepository.save(game);
    }

    //Encontrar juegos por genero
    public List<Game> findByGenre(Genre genre){
        return gameRepository.findByGenresContains(genre);
    }

    /*TAREA*/

    //Eliminar un juego
    public void deleteById(Integer id){
        gameRepository.deleteById(id);
    }

    //Modificar nombre por id
    public void updateById(Integer id, Game game){
        Game gameToUpdate = gameRepository.findById(id).orElseThrow(() -> new RuntimeException("Juego no encontrado"));
        gameToUpdate.name = game.name;
        gameRepository.save(gameToUpdate);
    }

}
