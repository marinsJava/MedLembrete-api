package br.com.medlembrete.aplicacao;

import br.com.medlembrete.dominio.medicamento.Medicamento;
import br.com.medlembrete.dominio.posologia.ConfiguracaoPosologia;
import br.com.medlembrete.dominio.tratamento.Conflito;
import br.com.medlembrete.dominio.tratamento.DetectorDeConflitos;
import br.com.medlembrete.dominio.tratamento.Dose;
import br.com.medlembrete.dominio.tratamento.GeradorDeDoses;
import br.com.medlembrete.dominio.tratamento.StatusTratamento;
import br.com.medlembrete.dominio.tratamento.Tratamento;
import br.com.medlembrete.infraestrutura.persistencia.RepositorioDeTratamentos;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ServicoDeTratamentos {

    private final RepositorioDeTratamentos repositorio;
    private final ServicoDeMedicamentos medicamentos;
    private final DetectorDeConflitos detector;
    private final GeradorDeDoses geradorDeDoses;

    public ServicoDeTratamentos(RepositorioDeTratamentos repositorio, ServicoDeMedicamentos medicamentos,
                                DetectorDeConflitos detector, GeradorDeDoses geradorDeDoses) {
        this.repositorio = repositorio;
        this.medicamentos = medicamentos;
        this.detector = detector;
        this.geradorDeDoses = geradorDeDoses;
    }

    @Transactional
    public Tratamento criar(Long medicamentoId, DadosDeTratamento dados) {
        Medicamento medicamento = medicamentos.buscar(medicamentoId);
        Tratamento tratamento = Tratamento.doMedicamento(medicamento)
                .comPosologia(dados.posologia())
                .durante(dados.periodo())
                .construir();
        return repositorio.save(tratamento);
    }

    @Transactional
    public Tratamento ativar(Long id, boolean confirmarConflito) {
        Tratamento tratamento = buscar(id);
        verificarConflitos(tratamento, confirmarConflito);
        tratamento.ativar();
        return repositorio.save(tratamento);
    }

    @Transactional
    public Tratamento pausar(Long id) {
        return aplicarTransicao(buscar(id), Tratamento::pausar);
    }

    @Transactional
    public Tratamento encerrar(Long id) {
        return aplicarTransicao(buscar(id), Tratamento::encerrar);
    }

    @Transactional
    public Tratamento alterarPosologia(Long id, ConfiguracaoPosologia novaPosologia) {
        Tratamento tratamento = buscar(id);
        tratamento.alterarPosologia(novaPosologia);
        return repositorio.save(tratamento);
    }

    public List<Dose> dosesDoDia(Long id, LocalDate dia) {
        return geradorDeDoses.dosesDoDia(buscar(id), dia);
    }

    public List<Tratamento> listar() {
        return repositorio.findAll();
    }

    public Tratamento buscar(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tratamento", id));
    }

    private void verificarConflitos(Tratamento tratamento, boolean confirmarConflito) {
        if (confirmarConflito) {
            return;
        }
        exigirSemConflito(tratamento);
    }

    private void exigirSemConflito(Tratamento tratamento) {
        List<Conflito> conflitos = detector.detectar(tratamento, repositorio.findByStatus(StatusTratamento.ATIVO));
        if (!conflitos.isEmpty()) {
            throw new ConflitoNaoConfirmadoException(conflitos);
        }
    }

    private Tratamento aplicarTransicao(Tratamento tratamento, java.util.function.Consumer<Tratamento> transicao) {
        transicao.accept(tratamento);
        return repositorio.save(tratamento);
    }
}
