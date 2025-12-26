package com.theatre.service;

import com.theatre.model.Hall;
import com.theatre.repository.HallRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class HallService {
    
    @Autowired
    private HallRepository hallRepository;
    
    public List<Hall> getAllHalls() {
        return hallRepository.findAll();
    }
    
    public Optional<Hall> getHallById(Long id) {
        return hallRepository.findById(id);
    }
    
    public Hall saveHall(Hall hall) {
        return hallRepository.save(hall);
    }
    
    public void deleteHall(Long id) {
        hallRepository.deleteById(id);
    }
    
    public Optional<Hall> findByName(String name) {
        return hallRepository.findByName(name);
    }
}




