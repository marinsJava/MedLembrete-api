package br.com.medlembrete.api;

import br.com.medlembrete.api.dto.MedicamentoRequest;
import br.com.medlembrete.api.dto.MedicamentoResponse;
import br.com.medlembrete.aplicacao.ServicoDeMedicamentos;
import br.com.medlembrete.dominio.medicamento.Medicamento;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/medicamentos")
public class MedicamentoController {

    private final ServicoDeMedicamentos servico;

    public MedicamentoController(ServicoDeMedicamentos servico) {
        this.servico = servico;
    }

    @PostMapping
    public ResponseEntity<MedicamentoResponse> cadastrar(@Valid @RequestBody MedicamentoRequest requisicao) {
        Medicamento medicamento = servico.cadastrar(requisicao.paraMedicamento());
        return ResponseEntity.created(URI.create("/medicamentos/" + medicamento.id()))
                .body(MedicamentoResponse.de(medicamento));
    }

    @GetMapping
    public List<MedicamentoResponse> listar() {
        return servico.listar().stream().map(MedicamentoResponse::de).toList();
    }

    @GetMapping("/{id}")
    public MedicamentoResponse buscar(@PathVariable Long id) {
        return MedicamentoResponse.de(servico.buscar(id));
    }
}
