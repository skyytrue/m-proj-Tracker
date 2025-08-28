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
    }

    @GetMapping("/by-user")
    }
}
