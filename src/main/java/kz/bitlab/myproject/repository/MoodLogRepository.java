package kz.bitlab.myproject.repository;

import kz.bitlab.myproject.entity.MoodLog;
import kz.bitlab.myproject.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface MoodLogRepository extends JpaRepository<MoodLog, Long> {
    List<MoodLog> findByUser(User user);
    Optional<MoodLog> findByUserAndDate(User user, LocalDate date);

}
