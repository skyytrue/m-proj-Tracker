package kz.bitlab.myproject.repository;

import kz.bitlab.myproject.entity.Habit;
import kz.bitlab.myproject.entity.HabitLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface HabitLogRepository extends JpaRepository<HabitLog, Long> {
    List<HabitLog> findByHabit(Habit habit);
    Optional<HabitLog> findByHabitAndDate(Habit habit, LocalDate date);
}
