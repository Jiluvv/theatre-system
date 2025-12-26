package com.theatre.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
public class Ticket {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "schedule_id", nullable = false)
    @NotNull(message = "Расписание обязательно")
    private Schedule schedule;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
    
    @Column(name = "buyer_name")
    private String buyerName;
    
    @Column(name = "buyer_phone")
    private String buyerPhone;
    
    @Column(name = "buyer_email")
    private String buyerEmail;
    
    @NotNull(message = "Номер места обязателен")
    @Column(name = "seat_number", nullable = false)
    private Integer seatNumber;
    
    @Column(name = "purchase_time", nullable = false)
    private LocalDateTime purchaseTime;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TicketStatus status = TicketStatus.RESERVED;
    
    // Конструкторы
    public Ticket() {
        this.purchaseTime = LocalDateTime.now();
    }
    
    public Ticket(Schedule schedule, User user, Integer seatNumber) {
        this.schedule = schedule;
        this.user = user;
        this.buyerName = user.getFullName() != null ? user.getFullName() : user.getUsername();
        this.buyerEmail = user.getEmail();
        this.seatNumber = seatNumber;
        this.purchaseTime = LocalDateTime.now();
    }
    
    public Ticket(Schedule schedule, String buyerName, String buyerPhone, Integer seatNumber) {
        this.schedule = schedule;
        this.buyerName = buyerName;
        this.buyerPhone = buyerPhone;
        this.seatNumber = seatNumber;
        this.purchaseTime = LocalDateTime.now();
    }
    
    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Schedule getSchedule() {
        return schedule;
    }
    
    public void setSchedule(Schedule schedule) {
        this.schedule = schedule;
    }
    
    public String getBuyerName() {
        return buyerName;
    }
    
    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }
    
    public String getBuyerPhone() {
        return buyerPhone;
    }
    
    public void setBuyerPhone(String buyerPhone) {
        this.buyerPhone = buyerPhone;
    }
    
    public String getBuyerEmail() {
        return buyerEmail;
    }
    
    public void setBuyerEmail(String buyerEmail) {
        this.buyerEmail = buyerEmail;
    }
    
    public Integer getSeatNumber() {
        return seatNumber;
    }
    
    public void setSeatNumber(Integer seatNumber) {
        this.seatNumber = seatNumber;
    }
    
    public LocalDateTime getPurchaseTime() {
        return purchaseTime;
    }
    
    public void setPurchaseTime(LocalDateTime purchaseTime) {
        this.purchaseTime = purchaseTime;
    }
    
    public TicketStatus getStatus() {
        return status;
    }
    
    public void setStatus(TicketStatus status) {
        this.status = status;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public enum TicketStatus {
        RESERVED,   // Забронирован
        PAID,       // Оплачен
        CANCELLED   // Отменен
    }
}

