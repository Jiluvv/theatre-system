package com.theatre.repository;

import com.theatre.model.Actor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {
    
    List<Actor> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
        String firstName, String lastName);
    
    @Query("SELECT a FROM Actor a WHERE a.firstName LIKE %:searchTerm% OR a.lastName LIKE %:searchTerm%")
    List<Actor> searchActors(@Param("searchTerm") String searchTerm);
    
    Optional<Actor> findById(Long id);
}




