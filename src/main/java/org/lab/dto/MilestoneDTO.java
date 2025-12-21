package org.lab.dto;

import java.time.LocalDate;

public record MilestoneDTO(String name, LocalDate start, LocalDate end) {
}