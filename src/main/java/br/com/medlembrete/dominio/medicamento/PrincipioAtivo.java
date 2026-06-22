package br.com.medlembrete.dominio.medicamento;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class PrincipioAtivo {

    @Column(name = "principio_ativo", nullable = false)
    private String nome;

    protected PrincipioAtivo() {
    }

    public PrincipioAtivo(String nome) {
        this.nome = normalizar(nome);
    }

    public boolean equivaleA(PrincipioAtivo outro) {
        return this.equals(outro);
    }

    public String nome() {
        return nome;
    }

    private static String normalizar(String nome) {
        Objects.requireNonNull(nome, "Princípio ativo é obrigatório");
        String normalizado = nome.strip().toLowerCase();
        exigirPreenchido(normalizado);
        return normalizado;
    }

    private static void exigirPreenchido(String nome) {
        if (nome.isBlank()) {
            throw new IllegalArgumentException("Princípio ativo não pode ser vazio");
        }
    }

    @Override
    public boolean equals(Object objeto) {
        return objeto instanceof PrincipioAtivo outro && Objects.equals(nome, outro.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome);
    }
}
