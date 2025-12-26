package com.theatre.config;

import com.theatre.model.*;
import com.theatre.repository.*;
import com.theatre.service.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private PlayService playService;
    
    @Autowired
    private ActorService actorService;
    
    @Autowired
    private HallService hallService;
    
    @Autowired
    private ScheduleService scheduleService;
    
    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // Создание ролей
        if (roleRepository.findByName("VIEWER").isEmpty()) {
            roleRepository.save(new Role("VIEWER"));
        }
        if (roleRepository.findByName("ADMIN").isEmpty()) {
            roleRepository.save(new Role("ADMIN"));
        }
        
        // Создание администратора по умолчанию
        if (userService.findByUsername("admin").isEmpty()) {
            userService.createUserWithRole("admin", "admin", "admin@theatre.ru", "ADMIN");
        }
        
        // Создание тестового зрителя
        if (userService.findByUsername("viewer").isEmpty()) {
            userService.createUserWithRole("viewer", "viewer", "viewer@theatre.ru", "VIEWER");
        }
        
        // Создание спектаклей
        if (playService.getAllPlays().isEmpty()) {
            createPlays();
        }
        
        // Создание актеров
        if (actorService.getAllActors().isEmpty()) {
            createActors();
        }
        
        // Создание залов
        if (hallService.getAllHalls().isEmpty()) {
            createHalls();
        }
        
        // Создание расписания
        if (scheduleService.getAllSchedules().isEmpty()) {
            createSchedules();
        }
    }
    
    private void createPlays() {
        Play play1 = new Play();
        play1.setTitle("Гамлет");
        play1.setAuthor("Уильям Шекспир");
        play1.setGenre("Трагедия");
        play1.setDuration(180);
        play1.setDescription("Великая трагедия о датском принце, который ищет мести за убийство отца.");
        play1.setPremiereDate(LocalDate.of(2024, 1, 15));
        playService.savePlay(play1);
        
        Play play2 = new Play();
        play2.setTitle("Ревизор");
        play2.setAuthor("Николай Гоголь");
        play2.setGenre("Комедия");
        play2.setDuration(150);
        play2.setDescription("Классическая комедия о провинциальном городе, ожидающем ревизора.");
        play2.setPremiereDate(LocalDate.of(2024, 2, 10));
        playService.savePlay(play2);
        
        Play play3 = new Play();
        play3.setTitle("Вишневый сад");
        play3.setAuthor("Антон Чехов");
        play3.setGenre("Драма");
        play3.setDuration(140);
        play3.setDescription("Проникновенная драма о русском дворянстве на рубеже эпох.");
        play3.setPremiereDate(LocalDate.of(2024, 3, 5));
        playService.savePlay(play3);
        
        Play play4 = new Play();
        play4.setTitle("Ромео и Джульетта");
        play4.setAuthor("Уильям Шекспир");
        play4.setGenre("Трагедия");
        play4.setDuration(160);
        play4.setDescription("Бессмертная история о любви двух молодых людей из враждующих семей.");
        play4.setPremiereDate(LocalDate.of(2024, 4, 20));
        playService.savePlay(play4);
        
        Play play5 = new Play();
        play5.setTitle("Гроза");
        play5.setAuthor("Александр Островский");
        play5.setGenre("Драма");
        play5.setDuration(170);
        play5.setDescription("Драма о конфликте между старым и новым укладом жизни в провинциальном городе.");
        play5.setPremiereDate(LocalDate.of(2024, 5, 12));
        playService.savePlay(play5);
    }
    
    private void createActors() {
        Actor actor1 = new Actor();
        actor1.setFirstName("Иван");
        actor1.setLastName("Петров");
        actor1.setBirthDate(LocalDate.of(1985, 5, 15));
        actor1.setEmail("ivan.petrov@theatre.ru");
        actor1.setPhone("+7 (999) 123-45-67");
        actor1.setBiography("Окончил ГИТИС в 2007 году. Играет в театре с 2008 года. Специализируется на драматических ролях.");
        actorService.saveActor(actor1);
        
        Actor actor2 = new Actor();
        actor2.setFirstName("Мария");
        actor2.setLastName("Сидорова");
        actor2.setBirthDate(LocalDate.of(1990, 8, 22));
        actor2.setEmail("maria.sidorova@theatre.ru");
        actor2.setPhone("+7 (999) 234-56-78");
        actor2.setBiography("Выпускница Щукинского училища. Дебютировала в 2012 году. Обладательница премии 'Золотая маска'.");
        actorService.saveActor(actor2);
        
        Actor actor3 = new Actor();
        actor3.setFirstName("Александр");
        actor3.setLastName("Иванов");
        actor3.setBirthDate(LocalDate.of(1988, 3, 10));
        actor3.setEmail("alexander.ivanov@theatre.ru");
        actor3.setPhone("+7 (999) 345-67-89");
        actor3.setBiography("Окончил МХАТ в 2010 году. Играет в театре более 10 лет. Мастер комедийных ролей.");
        actorService.saveActor(actor3);
        
        Actor actor4 = new Actor();
        actor4.setFirstName("Елена");
        actor4.setLastName("Козлова");
        actor4.setBirthDate(LocalDate.of(1992, 11, 5));
        actor4.setEmail("elena.kozlova@theatre.ru");
        actor4.setPhone("+7 (999) 456-78-90");
        actor4.setBiography("Молодая талантливая актриса. Окончила театральный институт в 2015 году.");
        actorService.saveActor(actor4);
        
        Actor actor5 = new Actor();
        actor5.setFirstName("Дмитрий");
        actor5.setLastName("Смирнов");
        actor5.setBirthDate(LocalDate.of(1987, 7, 18));
        actor5.setEmail("dmitry.smirnov@theatre.ru");
        actor5.setPhone("+7 (999) 567-89-01");
        actor5.setBiography("Опытный актер, играет в театре с 2009 года. Специализируется на классическом репертуаре.");
        actorService.saveActor(actor5);
        
        Actor actor6 = new Actor();
        actor6.setFirstName("Анна");
        actor6.setLastName("Волкова");
        actor6.setBirthDate(LocalDate.of(1991, 4, 30));
        actor6.setEmail("anna.volkova@theatre.ru");
        actor6.setPhone("+7 (999) 678-90-12");
        actor6.setBiography("Выпускница РАТИ-ГИТИС. Играет в театре с 2013 года. Обладательница награды 'Театральная премия'.");
        actorService.saveActor(actor6);
        
        // Связываем актеров со спектаклями
        linkActorsToPlays();
    }
    
    private void createHalls() {
        Hall hall1 = new Hall();
        hall1.setName("Большой зал");
        hall1.setTotalSeats(200);
        hall1.setDescription("Главный зал театра с отличной акустикой и удобными креслами.");
        hallService.saveHall(hall1);
        
        Hall hall2 = new Hall();
        hall2.setName("Малый зал");
        hall2.setTotalSeats(100);
        hall2.setDescription("Камерный зал для небольших постановок и экспериментальных спектаклей.");
        hallService.saveHall(hall2);
        
        Hall hall3 = new Hall();
        hall3.setName("Камерный зал");
        hall3.setTotalSeats(50);
        hall3.setDescription("Интимный зал для особых мероприятий и читок пьес.");
        hallService.saveHall(hall3);
    }
    
    @Transactional
    private void linkActorsToPlays() {
        var plays = playService.getAllPlays();
        var actors = actorService.getAllActors();
        
        if (plays.size() >= 5 && actors.size() >= 6) {
            // Используем EntityManager для загрузки сущностей в контексте персистентности
            // Гамлет
            Play play1 = entityManager.find(Play.class, plays.get(0).getId());
            Actor actor1 = entityManager.find(Actor.class, actors.get(0).getId());
            Actor actor2 = entityManager.find(Actor.class, actors.get(1).getId());
            if (play1 != null && actor1 != null && actor2 != null) {
                play1.getActors().add(actor1); // Иван Петров
                play1.getActors().add(actor2); // Мария Сидорова
                actor1.getPlays().add(play1);
                actor2.getPlays().add(play1);
                entityManager.merge(play1);
            }
            
            // Ревизор
            Play play2 = entityManager.find(Play.class, plays.get(1).getId());
            Actor actor3 = entityManager.find(Actor.class, actors.get(2).getId());
            Actor actor4 = entityManager.find(Actor.class, actors.get(3).getId());
            if (play2 != null && actor3 != null && actor4 != null) {
                play2.getActors().add(actor3); // Александр Иванов
                play2.getActors().add(actor4); // Елена Козлова
                actor3.getPlays().add(play2);
                actor4.getPlays().add(play2);
                entityManager.merge(play2);
            }
            
            // Вишневый сад
            Play play3 = entityManager.find(Play.class, plays.get(2).getId());
            Actor actor5 = entityManager.find(Actor.class, actors.get(4).getId());
            Actor actor6 = entityManager.find(Actor.class, actors.get(5).getId());
            if (play3 != null && actor5 != null && actor6 != null) {
                play3.getActors().add(actor5); // Дмитрий Смирнов
                play3.getActors().add(actor6); // Анна Волкова
                actor5.getPlays().add(play3);
                actor6.getPlays().add(play3);
                entityManager.merge(play3);
            }
            
            // Ромео и Джульетта
            Play play4 = entityManager.find(Play.class, plays.get(3).getId());
            if (play4 != null && actor1 != null && actor2 != null && actor4 != null) {
                play4.getActors().add(actor1); // Иван Петров
                play4.getActors().add(actor2); // Мария Сидорова
                play4.getActors().add(actor4); // Елена Козлова
                actor1.getPlays().add(play4);
                actor2.getPlays().add(play4);
                actor4.getPlays().add(play4);
                entityManager.merge(play4);
            }
            
            // Гроза
            Play play5 = entityManager.find(Play.class, plays.get(4).getId());
            if (play5 != null && actor5 != null && actor6 != null && actor3 != null) {
                play5.getActors().add(actor5); // Дмитрий Смирнов
                play5.getActors().add(actor6); // Анна Волкова
                play5.getActors().add(actor3); // Александр Иванов
                actor5.getPlays().add(play5);
                actor6.getPlays().add(play5);
                actor3.getPlays().add(play5);
                entityManager.merge(play5);
            }
        }
    }
    
    private void createSchedules() {
        var plays = playService.getAllPlays();
        var halls = hallService.getAllHalls();
        
        if (!plays.isEmpty() && !halls.isEmpty()) {
            // Гамлет в Большом зале
            Schedule schedule1 = new Schedule();
            schedule1.setPlay(plays.get(0));
            schedule1.setHall(halls.get(0));
            schedule1.setShowTime(LocalDateTime.now().plusDays(3).withHour(19).withMinute(0));
            schedule1.setPrice(1500.0);
            scheduleService.saveSchedule(schedule1);
            
            Schedule schedule2 = new Schedule();
            schedule2.setPlay(plays.get(0));
            schedule2.setHall(halls.get(0));
            schedule2.setShowTime(LocalDateTime.now().plusDays(7).withHour(19).withMinute(0));
            schedule2.setPrice(1500.0);
            scheduleService.saveSchedule(schedule2);
            
            // Ревизор в Малом зале
            Schedule schedule3 = new Schedule();
            schedule3.setPlay(plays.get(1));
            schedule3.setHall(halls.get(1));
            schedule3.setShowTime(LocalDateTime.now().plusDays(2).withHour(18).withMinute(30));
            schedule3.setPrice(1200.0);
            scheduleService.saveSchedule(schedule3);
            
            Schedule schedule4 = new Schedule();
            schedule4.setPlay(plays.get(1));
            schedule4.setHall(halls.get(1));
            schedule4.setShowTime(LocalDateTime.now().plusDays(5).withHour(18).withMinute(30));
            schedule4.setPrice(1200.0);
            scheduleService.saveSchedule(schedule4);
            
            // Вишневый сад в Большом зале
            Schedule schedule5 = new Schedule();
            schedule5.setPlay(plays.get(2));
            schedule5.setHall(halls.get(0));
            schedule5.setShowTime(LocalDateTime.now().plusDays(4).withHour(19).withMinute(30));
            schedule5.setPrice(1400.0);
            scheduleService.saveSchedule(schedule5);
            
            // Ромео и Джульетта в Большом зале
            Schedule schedule6 = new Schedule();
            schedule6.setPlay(plays.get(3));
            schedule6.setHall(halls.get(0));
            schedule6.setShowTime(LocalDateTime.now().plusDays(6).withHour(20).withMinute(0));
            schedule6.setPrice(1600.0);
            scheduleService.saveSchedule(schedule6);
            
            // Гроза в Малом зале
            Schedule schedule7 = new Schedule();
            schedule7.setPlay(plays.get(4));
            schedule7.setHall(halls.get(1));
            schedule7.setShowTime(LocalDateTime.now().plusDays(8).withHour(18).withMinute(0));
            schedule7.setPrice(1300.0);
            scheduleService.saveSchedule(schedule7);
        }
    }
}

