package br.com.medlembrete.dominio.medicamento;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "medicamento")
public class Medicamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeComercial;

    @Embedded
    private PrincipioAtivo principioAtivo;

    @Embedded
    private Dosagem dosagem;

    @Enumerated(EnumType.STRING)
    private FormaFarmaceutica forma;

    protected Medicamento() {
    }

    Medicamento(ConstrutorDeMedicamento construtor) {
        this.nomeComercial = construtor.nomeComercial();
        this.principioAtivo = construtor.principioAtivo();
        this.dosagem = construtor.dosagem();
        this.forma = construtor.forma();
    }

    public static ConstrutorDeMedicamento comNomeComercial(String nomeComercial) {
        return new ConstrutorDeMedicamento(nomeComercial);
    }

    public boolean compartilhaPrincipioAtivoCom(Medicamento outro) {
        return principioAtivo.equivaleA(outro.principioAtivo);
    }

    public Long id() {
        return id;
    }

    public String nomeComercial() {
        return nomeComercial;
    }

    public PrincipioAtivo principioAtivo() {
        return principioAtivo;
    }

    public Dosagem dosagem() {
        return dosagem;
    }

    public FormaFarmaceutica forma() {
        return forma;
    }
}
