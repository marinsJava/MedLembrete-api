package br.com.medlembrete.infraestrutura.agenda;

import java.time.LocalDate;
import java.util.List;

public record EventoGoogle(String summary, String description, List<String> recurrence,
                           LocalDate start, LocalDate end) {
}
