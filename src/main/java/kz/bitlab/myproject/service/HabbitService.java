package kz.bitlab.myproject.service;

import kz.bitlab.myproject.entity.Habit;
import kz.bitlab.myproject.entity.HabitLog;
import kz.bitlab.myproject.entity.User;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public interface HabbitService {
    Habit createHabit(Habit habit);
    List<Habit> getUserHabits(User user);
    HabitLog markHabitDone(Habit habit);
    List<HabitLog> getHabitLogs(Habit habit);
    Habit addHabit(Habit habit);
    HabitLog saveHabitLog(HabitLog habitLog);
    Optional<HabitLog> getLogByHabitAndDate(Habit habit, LocalDate date);
}
