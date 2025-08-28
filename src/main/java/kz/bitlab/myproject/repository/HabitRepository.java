package kz.bitlab.myproject.repository;

import kz.bitlab.myproject.entity.Habit;
import kz.bitlab.myproject.entity.HabitLog;
import kz.bitlab.myproject.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HabitRepository extends JpaRepository<Habit, Long> {
    List<Habit> findByUser(User user);

}
