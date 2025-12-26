package com.theatre.service;

import com.theatre.model.Play;
import com.theatre.repository.PlayRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PlayService {
    
    @Autowired
    private PlayRepository playRepository;
    
    public List<Play> getAllPlays() {
        return playRepository.findAll();
    }
    
    public Optional<Play> getPlayById(Long id) {
        return playRepository.findById(id);
    }
    
    public Play savePlay(Play play) {
        return playRepository.save(play);
    }
    
    public void deletePlay(Long id) {
        playRepository.deleteById(id);
    }
    
    public List<Play> searchPlays(String searchTerm) {
        return playRepository.searchPlays(searchTerm);
    }
    
    public List<Play> findByGenre(String genre) {
        return playRepository.findByGenre(genre);
    }
}




