package kz.bitlab.myproject.controller;

import kz.bitlab.myproject.entity.Habit;
import kz.bitlab.myproject.entity.User;
import kz.bitlab.myproject.service.HabbitService;
import kz.bitlab.myproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/habits")
@RequiredArgsConstructor
public class HabitController {
    private final HabbitService habbitService;
    private final UserService userService;

    @PostMapping
    public Habit addHabit(@RequestBody Habit habit) {
        return habbitService.addHabit(habit);
    }

    @GetMapping("/by-user")
    public List<Habit> getHabitsByUser(@RequestParam String username) {
        User user = userService.findByUsername(username).orElse(null);
        return habbitService.getUserHabits(user);
    }
}
