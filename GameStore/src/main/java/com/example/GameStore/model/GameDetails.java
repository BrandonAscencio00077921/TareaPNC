package com.example.GameStore.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.time.Year;
import java.util.UUID;

@Table(name = "game_details")
@Entity
public class GameDetails {
    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(length = 2000, nullable = false)
    public String about;

    @Min(1975)
    @Max(Year.MAX_VALUE)
    @Column(nullable = false)
    public Integer publishYear;

    //Relacion con Game - Foreign Key
    @OneToOne(optional = false)
    @JoinColumn(name = "game_id", unique = true)
    private Game game;

    //CONSTRUCTORES
    public GameDetails() {
    }

    public GameDetails(String about, Integer publishYear) {
        this.about = about;
        this.publishYear = publishYear;
    }

    public void setGame(Game game) {
        this.game = game;
    }
}
