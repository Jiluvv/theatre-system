package com.theatre.repository;

import com.theatre.model.Play;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayRepository extends JpaRepository<Play, Long> {
    
    List<Play> findByTitleContainingIgnoreCase(String title);
    
    List<Play> findByAuthorContainingIgnoreCase(String author);
    
    List<Play> findByGenre(String genre);
    
    @Query("SELECT p FROM Play p WHERE p.title LIKE %:searchTerm% OR p.author LIKE %:searchTerm%")
    List<Play> searchPlays(@Param("searchTerm") String searchTerm);
    
    Optional<Play> findById(Long id);
}




