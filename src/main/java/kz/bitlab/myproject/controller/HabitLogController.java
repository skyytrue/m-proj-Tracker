package kz.bitlab.myproject.controller;

import kz.bitlab.myproject.entity.Habit;
import kz.bitlab.myproject.entity.HabitLog;
import kz.bitlab.myproject.service.HabbitService;
import kz.bitlab.myproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/habits_log")
public class HabitLogController {

    private final HabbitService habbitService;
    private final UserService userService;

    @PostMapping
    public HabitLog saveHabitLog(@RequestBody HabitLog habitLog) {
        return habbitService.saveHabitLog(habitLog);
    }

    @GetMapping("/by-habit/{habitId}")
    public HabitLog getHabitLogByHabitId(@PathVariable Long habitId, @RequestParam(required = false) String date) {
        Habit habit =habbitService.getUserHabits(null)
                .stream().filter(h->h.getId().equals(habitId)).findFirst().orElseThrow();

                return habbitService.getLogByHabitAndDate(habit, LocalDate.parse(date)).orElseThrow();
    }

}
