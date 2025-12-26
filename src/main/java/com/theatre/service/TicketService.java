package com.theatre.service;

import com.theatre.model.Schedule;
import com.theatre.model.Ticket;
import com.theatre.model.Ticket.TicketStatus;
import com.theatre.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TicketService {
    
    @Autowired
    private TicketRepository ticketRepository;
    
    @Autowired
    private ScheduleService scheduleService;
    
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }
    
    public Optional<Ticket> getTicketById(Long id) {
        return ticketRepository.findById(id);
    }
    
    public Ticket saveTicket(Ticket ticket) {
        // Проверка доступности места
        Schedule schedule = ticket.getSchedule();
        List<Integer> occupiedSeats = ticketRepository.findOccupiedSeats(schedule.getId());
        
        if (occupiedSeats.contains(ticket.getSeatNumber())) {
            throw new IllegalArgumentException("Место " + ticket.getSeatNumber() + " уже занято");
        }
        
        if (ticket.getSeatNumber() < 1 || ticket.getSeatNumber() > schedule.getHall().getTotalSeats()) {
            throw new IllegalArgumentException("Некорректный номер места");
        }
        
        return ticketRepository.save(ticket);
    }
    
    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }
    
    public List<Ticket> getTicketsBySchedule(Long scheduleId) {
        return ticketRepository.findByScheduleId(scheduleId);
    }
    
    public List<Ticket> getTicketsByPhone(String phone) {
        return ticketRepository.findByBuyerPhone(phone);
    }
    
    public List<Integer> getAvailableSeats(Long scheduleId) {
        Schedule schedule = scheduleService.getScheduleById(scheduleId)
            .orElseThrow(() -> new IllegalArgumentException("Расписание не найдено"));
        
        List<Integer> occupiedSeats = ticketRepository.findOccupiedSeats(scheduleId);
        List<Integer> availableSeats = new java.util.ArrayList<>();
        
        for (int i = 1; i <= schedule.getHall().getTotalSeats(); i++) {
            if (!occupiedSeats.contains(i)) {
                availableSeats.add(i);
            }
        }
        
        return availableSeats;
    }
    
    public Ticket updateTicketStatus(Long id, TicketStatus status) {
        Ticket ticket = ticketRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Билет не найден"));
        ticket.setStatus(status);
        return ticketRepository.save(ticket);
    }
    
    public List<Ticket> getTicketsByUser(Long userId) {
        return ticketRepository.findByUserId(userId);
    }
    
    public List<Integer> getOccupiedSeats(Long scheduleId) {
        return ticketRepository.findOccupiedSeats(scheduleId);
    }
}

