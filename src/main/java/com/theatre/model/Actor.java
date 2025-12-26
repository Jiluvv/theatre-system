package com.theatre.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "actors")
public class Actor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Имя обязательно")
    @Column(nullable = false)
    private String firstName;
    
    @NotBlank(message = "Фамилия обязательна")
    @Column(nullable = false)
    private String lastName;
    
    @Column(name = "birth_date")
    private LocalDate birthDate;
    
    @Email(message = "Некорректный email")
    private String email;
    
    private String phone;
    
    @Column(length = 1000)
    private String biography;
    
    @ManyToMany(mappedBy = "actors", fetch = FetchType.LAZY)
    private Set<Play> plays = new HashSet<>();
    
    // Конструкторы
    public Actor() {
    }
    
    public Actor(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public LocalDate getBirthDate() {
        return birthDate;
    }
    
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getBiography() {
        return biography;
    }
    
    public void setBiography(String biography) {
        this.biography = biography;
    }
    
    public Set<Play> getPlays() {
        return plays;
    }
    
    public void setPlays(Set<Play> plays) {
        this.plays = plays;
    }
}




