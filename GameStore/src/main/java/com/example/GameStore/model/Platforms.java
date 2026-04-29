package com.example.GameStore.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Table(name = "platforms")
@Entity
public class Platforms {
    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false)
    public String name;

    @Column(nullable = false)
    public String company;

    //Relacion con Game
    @ManyToMany(mappedBy = "platforms")
    private List<Game> games = new ArrayList<>();

    //CONSTRUCTORES
    public Platforms() {
    }

    public Platforms(String name, String company) {
        this.name = name;
        this.company = company;
    }
}
