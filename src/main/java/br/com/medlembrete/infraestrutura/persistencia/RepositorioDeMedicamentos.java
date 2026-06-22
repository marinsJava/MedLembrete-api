package br.com.medlembrete.infraestrutura.persistencia;

import br.com.medlembrete.dominio.medicamento.Medicamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioDeMedicamentos extends JpaRepository<Medicamento, Long> {
}
