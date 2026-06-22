package br.com.medlembrete.dominio.tratamento;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;

@Embeddable
public class Periodo {

    @Column(name = "inicio", nullable = false)
    private LocalDate inicio;

    @Column(name = "fim")
    private LocalDate fim;

    protected Periodo() {
    }

    private Periodo(LocalDate inicio, LocalDate fim) {
        this.inicio = Objects.requireNonNull(inicio, "Data de início é obrigatória");
        this.fim = fim;
    }

    public static Periodo porDuracao(LocalDate inicio, int diasDeTratamento) {
        return new Periodo(inicio, inicio.plusDays(diasDeTratamento));
    }

    public static Periodo continuo(LocalDate inicio) {
        return new Periodo(inicio, null);
    }

    public boolean ehContinuo() {
        return fim == null;
    }

    public boolean sobrepoe(Periodo outro) {
        return naoTerminaAntesDe(outro.inicio) && outro.naoTerminaAntesDe(inicio);
    }

    public LocalDate inicio() {
        return inicio;
    }

    public Optional<LocalDate> fim() {
        return Optional.ofNullable(fim);
    }

    private boolean naoTerminaAntesDe(LocalDate data) {
        return ehContinuo() || !fim.isBefore(data);
    }
}
