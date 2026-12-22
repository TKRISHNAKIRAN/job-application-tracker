package com.kiran.jobtracker;

import java.time.LocalDate;

public record Application(
        Long id,
        String company,
        String role,
        String location,
        String status,
        LocalDate appliedDate,
        LocalDate interviewDate,
        String jobLink,
        String notes) {
}
