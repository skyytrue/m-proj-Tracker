package kz.bitlab.myproject.dto;

import kz.bitlab.myproject.entity.HabitLog;

import java.time.LocalDate;

public record HabitLogDto(
        LocalDate date,
         HabitLog.Status status
) {
}
