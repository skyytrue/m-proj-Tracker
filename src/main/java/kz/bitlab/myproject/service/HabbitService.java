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
    List<HabitLog> getHabitLogs(Habit habit);
}
