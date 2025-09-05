package com.example.fetch.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.fetch.entity.Ground;
import com.example.fetch.repository.GroundRepository;

import java.util.List;

@RestController
@RequestMapping("/grounds")  // base path
public class GroundController {

    private final GroundRepository repo;

    public GroundController(GroundRepository repo) {
        this.repo = repo;
    }

    // ✅ GET all
    @GetMapping
    public List<Ground> getAll() {
        return repo.findAll();
    }

    // ✅ GET by id
    @GetMapping("/{id}")
    public ResponseEntity<Ground> getById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ GET by location
    @GetMapping("/location/{location}")
    public List<Ground> getByLocation(@PathVariable String location) {
        return repo.findByLocation(location);
    }

    // ✅ POST (add new ground)
    @PostMapping
    public Ground addGround(@RequestBody Ground ground) {
        return repo.save(ground);
    }

    // ✅ PUT (update ground by id)
    @PutMapping("/{id}")
    public ResponseEntity<Ground> updateGround(@PathVariable Long id, @RequestBody Ground updatedGround) {
        return repo.findById(id)
                .map(ground -> {
                    ground.setName(updatedGround.getName());
                    ground.setLocation(updatedGround.getLocation());
                    ground.setType(updatedGround.getType());
                    ground.setPricePerHour(updatedGround.getPricePerHour());
                    repo.save(ground);
                    return ResponseEntity.ok(ground);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGround(@PathVariable Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
