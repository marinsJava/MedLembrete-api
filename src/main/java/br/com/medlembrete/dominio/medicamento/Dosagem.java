package br.com.medlembrete.dominio.medicamento;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class Dosagem {

    @Column(name = "dosagem_valor", nullable = false)
    private double valor;

    @Column(name = "dosagem_unidade", nullable = false)
    private String unidade;

    protected Dosagem() {
    }

    public Dosagem(double valor, String unidade) {
        exigirPositivo(valor);
        this.valor = valor;
        this.unidade = Objects.requireNonNull(unidade, "Unidade é obrigatória");
    }

    public double valor() {
        return valor;
    }

    public String unidade() {
        return unidade;
    }

    private static void exigirPositivo(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Dosagem deve ser positiva");
        }
    }

    @Override
    public String toString() {
        return valor + " " + unidade;
    }
}
