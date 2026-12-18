package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.services.SneakerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/sneakers")
@CrossOrigin
public class SneakerController {
    private SneakerService sneakerService;

    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    @GetMapping
    public List<Sneaker> getAll(@RequestParam(required = false) String brand,
                                @RequestParam(required = false) BigDecimal minPrice,
                                @RequestParam(required = false) BigDecimal maxPrice,
                                @RequestParam(required = false) Boolean limited) {
        return sneakerService.search(brand, minPrice, maxPrice, limited);
    }

    @GetMapping("/{id}")
    public Sneaker getById(@PathVariable int id) {
        if (id <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sneaker id can't be negative");
        }

        Sneaker sneaker = sneakerService.getById(id);

        if (sneaker == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with id " + id);
        }

        return sneaker;
    }

    @PostMapping
    public ResponseEntity<Sneaker> create(@RequestBody Sneaker sneaker) {
        Sneaker savedSneaker = sneakerService.create(sneaker);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedSneaker);
    }

    @PutMapping("/{id}")
    public Sneaker update(@RequestBody Sneaker sneaker, @PathVariable int id) {
        Sneaker updatedSneaker = sneakerService.update(sneaker, id);

        if (updatedSneaker == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with id " + id);
        }

        return updatedSneaker;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        boolean deleted = sneakerService.delete(id);

        if (!deleted) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with id " + id);
        }

        return ResponseEntity.noContent().build();
    }
}
