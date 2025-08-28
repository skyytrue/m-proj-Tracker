package kz.bitlab.myproject.service.impl;

import jakarta.transaction.Transactional;
import kz.bitlab.myproject.entity.Habit;
import kz.bitlab.myproject.entity.User;
import kz.bitlab.myproject.entity.HabitLog;
import kz.bitlab.myproject.repository.HabitLogRepository;
import kz.bitlab.myproject.repository.HabitRepository;
import kz.bitlab.myproject.service.HabbitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HabbitServiceImpl implements HabbitService {
    private final HabitRepository habitRepository;
    private final HabitLogRepository habitLogRepository;

    @Override
    public Habit createHabit(Habit habit) {

        return habitRepository.save(habit);
    }

    @Override
    public List<Habit> getUserHabits(User user) {
        return habitRepository.findByUser(user);
    }

    @Override
    public HabitLog markHabitDone(Habit habit) {
        HabitLog habitLog = new HabitLog();
        habitLog.setHabit(habit);
        habitLog.setDone(true);
        habitLog.setDate(java.time.LocalDate.now());

        return habitLogRepository.save(habitLog);
    }

    @Override
    public List<HabitLog> getHabitLogs(Habit habit) {
        return habitLogRepository.findByHabit(habit);
    }

    @Override
    public Habit addHabit(Habit habit) {
        return habitRepository.save(habit);
    }

    @Override
    public HabitLog saveHabitLog(HabitLog habitLog) {
        return habitLogRepository.save(habitLog);
    }

    @Override
    public Optional<HabitLog> getLogByHabitAndDate(Habit habit, LocalDate date) {
        return habitLogRepository.findByHabitAndDate(habit, date);
    }
}
