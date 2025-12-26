package com.theatre.service;

import com.theatre.model.Actor;
import com.theatre.repository.ActorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ActorService {
    
    @Autowired
    private ActorRepository actorRepository;
    
    public List<Actor> getAllActors() {
        return actorRepository.findAll();
    }
    
    public Optional<Actor> getActorById(Long id) {
        return actorRepository.findById(id);
    }
    
    public Actor saveActor(Actor actor) {
        return actorRepository.save(actor);
    }
    
    public void deleteActor(Long id) {
        actorRepository.deleteById(id);
    }
    
    public List<Actor> searchActors(String searchTerm) {
        return actorRepository.searchActors(searchTerm);
    }
}




