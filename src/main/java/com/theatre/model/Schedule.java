package com.theatre.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "schedules")
public class Schedule {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "play_id", nullable = false)
    @NotNull(message = "Спектакль обязателен")
    private Play play;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hall_id", nullable = false)
    @NotNull(message = "Зал обязателен")
    private Hall hall;
    
    @Column(name = "show_time", nullable = false)
    @NotNull(message = "Время показа обязательно")
    private LocalDateTime showTime;
    
    @NotNull(message = "Цена обязательна")
    @PositiveOrZero(message = "Цена должна быть неотрицательной")
    @Column(nullable = false)
    private Double price;
    
    @OneToMany(mappedBy = "schedule", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Ticket> tickets = new HashSet<>();
    
    // Конструкторы
    public Schedule() {
    }
    
    public Schedule(Play play, Hall hall, LocalDateTime showTime, Double price) {
        this.play = play;
        this.hall = hall;
        this.showTime = showTime;
        this.price = price;
    }
    
    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Play getPlay() {
        return play;
    }
    
    public void setPlay(Play play) {
        this.play = play;
    }
    
    public Hall getHall() {
        return hall;
    }
    
    public void setHall(Hall hall) {
        this.hall = hall;
    }
    
    public LocalDateTime getShowTime() {
        return showTime;
    }
    
    public void setShowTime(LocalDateTime showTime) {
        this.showTime = showTime;
    }
    
    public Double getPrice() {
        return price;
    }
    
    public void setPrice(Double price) {
        this.price = price;
    }
    
    public Set<Ticket> getTickets() {
        return tickets;
    }
    
    public void setTickets(Set<Ticket> tickets) {
        this.tickets = tickets;
    }
    
    public Integer getAvailableSeats() {
        return hall.getTotalSeats() - tickets.size();
    }
}




