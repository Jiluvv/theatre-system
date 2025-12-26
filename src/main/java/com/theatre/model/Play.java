package com.theatre.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "plays")
public class Play {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Название спектакля обязательно")
    @Column(nullable = false)
    private String title;
    
    @NotBlank(message = "Автор обязателен")
    @Column(nullable = false)
    private String author;
    
    @NotBlank(message = "Жанр обязателен")
    private String genre;
    
    @NotNull(message = "Продолжительность обязательна")
    @Positive(message = "Продолжительность должна быть положительной")
    private Integer duration; // в минутах
    
    @Column(length = 1000)
    private String description;
    
    @Column(name = "premiere_date")
    private LocalDate premiereDate;
    
    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "play_actors",
        joinColumns = @JoinColumn(name = "play_id"),
        inverseJoinColumns = @JoinColumn(name = "actor_id")
    )
    private Set<Actor> actors = new HashSet<>();
    
    @OneToMany(mappedBy = "play", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Schedule> schedules = new HashSet<>();
    
    // Конструкторы
    public Play() {
    }
    
    public Play(String title, String author, String genre, Integer duration) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.duration = duration;
    }
    
    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public String getGenre() {
        return genre;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    public Integer getDuration() {
        return duration;
    }
    
    public void setDuration(Integer duration) {
        this.duration = duration;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public LocalDate getPremiereDate() {
        return premiereDate;
    }
    
    public void setPremiereDate(LocalDate premiereDate) {
        this.premiereDate = premiereDate;
    }
    
    public Set<Actor> getActors() {
        return actors;
    }
    
    public void setActors(Set<Actor> actors) {
        this.actors = actors;
    }
    
    public void addActor(Actor actor) {
        this.actors.add(actor);
        actor.getPlays().add(this);
    }
    
    public void removeActor(Actor actor) {
        this.actors.remove(actor);
        actor.getPlays().remove(this);
    }
    
    public Set<Schedule> getSchedules() {
        return schedules;
    }
    
    public void setSchedules(Set<Schedule> schedules) {
        this.schedules = schedules;
    }
}




