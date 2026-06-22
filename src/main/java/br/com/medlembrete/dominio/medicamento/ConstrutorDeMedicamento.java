package br.com.medlembrete.dominio.medicamento;

import java.util.Objects;

public final class ConstrutorDeMedicamento {

    private final String nomeComercial;
    private PrincipioAtivo principioAtivo;
    private Dosagem dosagem;
    private FormaFarmaceutica forma;

    ConstrutorDeMedicamento(String nomeComercial) {
        this.nomeComercial = Objects.requireNonNull(nomeComercial, "Nome comercial é obrigatório");
    }

    public ConstrutorDeMedicamento doPrincipioAtivo(String principioAtivo) {
        this.principioAtivo = new PrincipioAtivo(principioAtivo);
        return this;
    }

    public ConstrutorDeMedicamento naDosagem(Dosagem dosagem) {
        this.dosagem = dosagem;
        return this;
    }

    public ConstrutorDeMedicamento naForma(FormaFarmaceutica forma) {
        this.forma = forma;
        return this;
    }

    public Medicamento construir() {
        exigirCamposObrigatorios();
        return new Medicamento(this);
    }

    private void exigirCamposObrigatorios() {
        Objects.requireNonNull(principioAtivo, "Princípio ativo é obrigatório");
        Objects.requireNonNull(dosagem, "Dosagem é obrigatória");
        Objects.requireNonNull(forma, "Forma farmacêutica é obrigatória");
    }

    String nomeComercial() {
        return nomeComercial;
    }

    PrincipioAtivo principioAtivo() {
        return principioAtivo;
    }

    Dosagem dosagem() {
        return dosagem;
    }

    FormaFarmaceutica forma() {
        return forma;
    }
}
