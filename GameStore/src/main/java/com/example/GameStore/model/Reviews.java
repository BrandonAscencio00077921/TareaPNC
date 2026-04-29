package com.example.GameStore.model;

import jakarta.persistence.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Table(name = "reviews",
uniqueConstraints = {
        @UniqueConstraint(columnNames = {
                "username", "game_id"
        })
})
@Entity
public class Reviews {
    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    public String username;

    @Column(nullable = false)
    public Integer rating;

    @Column(length = 1000, nullable = false)
    public String comment;

    //Relacion con Game
    @ManyToOne
    @JoinColumn(name = "game_id", nullable = false)
    private Game game;

    //CONSTRUCTORES
    public Reviews() {
    }

    public Reviews(String user, Integer rating, String comment) {
        this.username = username;
        this.rating = rating;
        this.comment = comment;
    }

    public void setGame(Optional<Game> game) {
        this.game = game.orElse(null);
    }
}
