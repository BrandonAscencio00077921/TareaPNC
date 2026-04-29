package com.example.GameStore.model;

import com.example.GameStore.enums.Classification;
import com.example.GameStore.enums.Genre;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotEmpty;import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "video_games")
public class Game {
    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;

    @Column(nullable = false, unique = true)
    public String name;

    //Usar ENUM para Genre y Classification

    //Multiples Genre
    @ElementCollection(targetClass = Genre.class)
    @CollectionTable(
            name = "game_genres",
            joinColumns = @JoinColumn(name = "game_id")
    )
    @Column(name = "genre", nullable = false)
    @Enumerated(EnumType.STRING)
    private List<Genre> genres = new ArrayList<>();

    //Una sola Classification
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public Classification classification;

    @Column(name = "game_developer", nullable = false)
    public String dev;

    //Relacion GameDetails
    @OneToOne(mappedBy = "game", cascade = CascadeType.ALL, orphanRemoval = true)
    private GameDetails gameDetails;

    //Relacion con Reviews
    @OneToMany(mappedBy = "game")
    private List<Reviews> reviews = new ArrayList<>();

    //Relacion con Platforms
    @ManyToMany
    @JoinTable(
            name = "game_platforms",
            joinColumns = @JoinColumn(name = "game_id"),
            inverseJoinColumns = @JoinColumn(name = "platform_id"),
            //Evita que se repita un Game en un mismo Platform
            uniqueConstraints = @UniqueConstraint(
                    columnNames = {"game_id", "platform_id"}
            )
    )
    public List<Platforms> platforms = new ArrayList<>();

    //Sirve como intermediario para las plataformas
    @Transient
    public List<UUID> platformIds;

    //CONSTRUCTORES
    public Game(){}

    public Game(Integer id, String name, List<Genre> genres, Classification classification, String dev) {
        this.id = id;
        this.name = name;
        this.genres = genres;
        this.classification = classification;
        this.dev = dev;
    }

    public GameDetails getGameDetails() {
        return gameDetails;
    }
}
