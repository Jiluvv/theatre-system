package com.theatre.service;

import com.theatre.model.Schedule;
import com.theatre.repository.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ScheduleService {
    
    @Autowired
    private ScheduleRepository scheduleRepository;
    
    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }
    
    public Optional<Schedule> getScheduleById(Long id) {
        return scheduleRepository.findById(id);
    }
    
    public Schedule saveSchedule(Schedule schedule) {
        return scheduleRepository.save(schedule);
    }
    
    public void deleteSchedule(Long id) {
        scheduleRepository.deleteById(id);
    }
    
    public List<Schedule> getUpcomingShows() {
        return scheduleRepository.findUpcomingShows(LocalDateTime.now());
    }
    
    public List<Schedule> getUpcomingShowsByPlay(Long playId) {
        return scheduleRepository.findUpcomingShowsByPlay(playId, LocalDateTime.now());
    }
    
    public List<Schedule> getSchedulesByPlay(Long playId) {
        return scheduleRepository.findByPlayId(playId);
    }
    
    public List<Schedule> getSchedulesByHall(Long hallId) {
        return scheduleRepository.findByHallId(hallId);
    }
}




