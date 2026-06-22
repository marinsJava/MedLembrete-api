package br.com.medlembrete.infraestrutura.persistencia;

import br.com.medlembrete.dominio.tratamento.StatusTratamento;
import br.com.medlembrete.dominio.tratamento.Tratamento;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioDeTratamentos extends JpaRepository<Tratamento, Long> {

    List<Tratamento> findByStatus(StatusTratamento status);
}
