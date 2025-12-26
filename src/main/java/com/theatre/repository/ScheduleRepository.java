package com.theatre.repository;

import com.theatre.model.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    
    List<Schedule> findByPlayId(Long playId);
    
    List<Schedule> findByHallId(Long hallId);
    
    List<Schedule> findByShowTimeBetween(LocalDateTime start, LocalDateTime end);
    
    @Query("SELECT s FROM Schedule s WHERE s.showTime >= :now ORDER BY s.showTime ASC")
    List<Schedule> findUpcomingShows(@Param("now") LocalDateTime now);
    
    @Query("SELECT s FROM Schedule s WHERE s.play.id = :playId AND s.showTime >= :now ORDER BY s.showTime ASC")
    List<Schedule> findUpcomingShowsByPlay(@Param("playId") Long playId, @Param("now") LocalDateTime now);
    
    Optional<Schedule> findById(Long id);
}




