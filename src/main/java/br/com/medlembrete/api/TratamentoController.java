package br.com.medlembrete.api;

import br.com.medlembrete.api.dto.DoseResponse;
import br.com.medlembrete.api.dto.PosologiaRequest;
import br.com.medlembrete.api.dto.TratamentoRequest;
import br.com.medlembrete.api.dto.TratamentoResponse;
import br.com.medlembrete.aplicacao.DadosDeTratamento;
import br.com.medlembrete.aplicacao.ServicoDeTratamentos;
import br.com.medlembrete.dominio.tratamento.Tratamento;
import jakarta.validation.Valid;
import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tratamentos")
public class TratamentoController {

    private final ServicoDeTratamentos servico;

    public TratamentoController(ServicoDeTratamentos servico) {
        this.servico = servico;
    }

    @PostMapping
    public ResponseEntity<TratamentoResponse> criar(@Valid @RequestBody TratamentoRequest requisicao) {
        Tratamento tratamento = servico.criar(requisicao.medicamentoId(), dadosDe(requisicao));
        return ResponseEntity.created(URI.create("/tratamentos/" + tratamento.id()))
                .body(TratamentoResponse.de(tratamento));
    }

    @GetMapping
    public List<TratamentoResponse> listar() {
        return servico.listar().stream().map(TratamentoResponse::de).toList();
    }

    @GetMapping("/{id}")
    public TratamentoResponse buscar(@PathVariable Long id) {
        return TratamentoResponse.de(servico.buscar(id));
    }

    @PostMapping("/{id}/ativar")
    public TratamentoResponse ativar(@PathVariable Long id,
                                     @RequestParam(defaultValue = "false") boolean confirmarConflito) {
        return TratamentoResponse.de(servico.ativar(id, confirmarConflito));
    }

    @PostMapping("/{id}/pausar")
    public TratamentoResponse pausar(@PathVariable Long id) {
        return TratamentoResponse.de(servico.pausar(id));
    }

    @PostMapping("/{id}/encerrar")
    public TratamentoResponse encerrar(@PathVariable Long id) {
        return TratamentoResponse.de(servico.encerrar(id));
    }

    @PutMapping("/{id}/posologia")
    public TratamentoResponse alterarPosologia(@PathVariable Long id,
                                               @Valid @RequestBody PosologiaRequest requisicao) {
        return TratamentoResponse.de(servico.alterarPosologia(id, ConversorDePosologia.paraConfiguracao(requisicao)));
    }

    @GetMapping("/{id}/doses")
    public List<DoseResponse> doses(@PathVariable Long id,
                                    @RequestParam(required = false)
                                    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dia) {
        return servico.dosesDoDia(id, diaOuHoje(dia)).stream().map(DoseResponse::de).toList();
    }

    private static DadosDeTratamento dadosDe(TratamentoRequest requisicao) {
        return new DadosDeTratamento(
                ConversorDePosologia.paraConfiguracao(requisicao.posologia()),
                requisicao.periodo().paraPeriodo());
    }

    private static LocalDate diaOuHoje(LocalDate dia) {
        return dia == null ? LocalDate.now() : dia;
    }
}
