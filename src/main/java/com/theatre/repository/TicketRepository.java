package com.theatre.repository;

import com.theatre.model.Ticket;
import com.theatre.model.Ticket.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    
    List<Ticket> findByScheduleId(Long scheduleId);
    
    List<Ticket> findByBuyerPhone(String buyerPhone);
    
    List<Ticket> findByStatus(TicketStatus status);
    
    @Query("SELECT t FROM Ticket t WHERE t.schedule.id = :scheduleId AND t.status != 'CANCELLED'")
    List<Ticket> findActiveTicketsBySchedule(@Param("scheduleId") Long scheduleId);
    
    @Query("SELECT t.seatNumber FROM Ticket t WHERE t.schedule.id = :scheduleId AND t.status != 'CANCELLED'")
    List<Integer> findOccupiedSeats(@Param("scheduleId") Long scheduleId);
    
    @Query("SELECT t FROM Ticket t WHERE t.user.id = :userId")
    List<Ticket> findByUserId(@Param("userId") Long userId);
    
    Optional<Ticket> findById(Long id);
}

