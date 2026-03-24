package com.universite.gestion_cours.controller;

import com.universite.gestion_cours.exception.CoursNotFoundException;
import com.universite.gestion_cours.model.Cours;
import com.universite.gestion_cours.service.CoursService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/cours")
public class CoursController {

    @Autowired
    private CoursService service;

    // GET /api/cours?page=0&size=5 — avec pagination
    @GetMapping
    public Page<Cours> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.findAll(PageRequest.of(page, size));
    }

    // GET /api/cours/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Cours> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    // POST /api/cours
    @PostMapping
    public ResponseEntity<Cours> create(@Valid @RequestBody Cours cours) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(cours));
    }

    // PUT /api/cours/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Cours> update(@PathVariable Long id, @Valid @RequestBody Cours cours) {
        return ResponseEntity.ok(service.update(id, cours));
    }

    // PATCH /api/cours/{id}
    @PatchMapping("/{id}")
    public ResponseEntity<Cours> patch(@PathVariable Long id, @RequestBody Cours cours) {
        return ResponseEntity.ok(service.patch(id, cours));
    }

    // DELETE /api/cours/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }

    // Gestion des erreurs 404
    @ExceptionHandler(CoursNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(CoursNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                "error", ex.getMessage(),
                "timestamp", LocalDateTime.now().toString()
        ));
    }
}