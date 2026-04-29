package com.example.GameStore.controllers;

import com.example.GameStore.enums.Genre;
import com.example.GameStore.model.Game;
import com.example.GameStore.services.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("game")
public class GameController {

    @Autowired
    public GameService gameService;

    //Obtener todos los juegos: GET http://localhost:8080/game
    @GetMapping
    public ResponseEntity<List<Game>> getAll(){
        return ResponseEntity.ok(gameService.getAll());
    }

    //Crear juego: POST http://localhost:8080/game
    @PostMapping
    public ResponseEntity<Void> createGame(@RequestBody Game game) {
        try {
            gameService.createGame(game);
            return ResponseEntity.status(HttpStatus.CREATED).build();

        }catch (Exception e){return ResponseEntity.badRequest().build();}
    }
    //Buscar mediante genero: GET http://localhost:8080/game/genre?genre=Sandbox
    @GetMapping("/genre")
    public ResponseEntity<List<Game>> getByGenre(@Param("genre") Genre genre){
        return ResponseEntity.ok(gameService.findByGenre(genre));
    }

    //Eliminar un juego: DELETE http://localhost:8080/game/2
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGameById(@PathVariable Integer id){
        gameService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    //Modificar nombre por id: PUT http://localhost:8080/game/2
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Integer id, @RequestBody Game game){
        gameService.updateById(id, game);
        return ResponseEntity.noContent().build();
    }

}
