package br.com.medlembrete.aplicacao;

import br.com.medlembrete.dominio.medicamento.Medicamento;
import br.com.medlembrete.infraestrutura.persistencia.RepositorioDeMedicamentos;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ServicoDeMedicamentos {

    private final RepositorioDeMedicamentos repositorio;

    public ServicoDeMedicamentos(RepositorioDeMedicamentos repositorio) {
        this.repositorio = repositorio;
    }

    public Medicamento cadastrar(Medicamento medicamento) {
        return repositorio.save(medicamento);
    }

    public List<Medicamento> listar() {
        return repositorio.findAll();
    }

    public Medicamento buscar(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Medicamento", id));
    }
}
