package com.example.GameStore.controllers;

import com.example.GameStore.model.Platforms;
import com.example.GameStore.services.PlatformsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController()
@RequestMapping("platforms")
public class PlatformsController {

    @Autowired
    public PlatformsService platformsService;

    @GetMapping
    public ResponseEntity<List<Platforms>> getAll(){
        return ResponseEntity.ok(platformsService.findAll());
    }

    @PostMapping
    public ResponseEntity<Void> save(@RequestBody Platforms platforms){
        try {
            platformsService.createPlatform(platforms);
            return ResponseEntity.ok().build();
        }catch (Exception e){return ResponseEntity.badRequest().build();}
    }

    @GetMapping("/id")
    public ResponseEntity<Optional<Platforms>> getByUUID(@RequestParam UUID id){
        return ResponseEntity.ok(platformsService.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id){
        platformsService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable UUID id, @RequestBody Platforms platforms){
        platformsService.updateById(id, platforms);
        return ResponseEntity.ok().build();
    }

}
