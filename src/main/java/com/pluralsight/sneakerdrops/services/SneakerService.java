package com.pluralsight.sneakerdrops.services;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.repository.SneakerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SneakerService {
    private SneakerRepository sneakerRepository;

    public SneakerService(SneakerRepository sneakerRepository) {
        this.sneakerRepository = sneakerRepository;
    }

    public List<Sneaker> getAll() {
        return sneakerRepository.findAll();
    }

    public Sneaker getById(int id) {
        return sneakerRepository.findById(id).orElse(null);
    }

    public Sneaker create(Sneaker sneaker) {
        sneaker.setSneakerId(0);
        return sneakerRepository.save(sneaker);
    }

    public Sneaker update(Sneaker sneaker, int id) {
        Sneaker existing = getById(id);
        if (existing == null) {
            return null;
        }

        existing.setBrand(sneaker.getBrand());
        existing.setModel(sneaker.getModel());
        existing.setPrice(sneaker.getPrice());
        existing.setReleaseYear(sneaker.getReleaseYear());
        existing.setLimitedEdition(sneaker.isLimitedEdition());

        return sneakerRepository.save(existing);
    }

    public boolean delete(int id) {
        if(!sneakerRepository.existsById(id)) {
            return false;
        }

        sneakerRepository.deleteById(id);
        return true;
    }
}
