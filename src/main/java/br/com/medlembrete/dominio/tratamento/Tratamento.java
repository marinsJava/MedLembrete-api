package br.com.medlembrete.dominio.tratamento;

import br.com.medlembrete.dominio.evento.PosologiaAlterada;
import br.com.medlembrete.dominio.evento.TratamentoAtivado;
import br.com.medlembrete.dominio.evento.TratamentoEncerrado;
import br.com.medlembrete.dominio.evento.TratamentoPausado;
import br.com.medlembrete.dominio.medicamento.Medicamento;
import br.com.medlembrete.dominio.posologia.ConfiguracaoPosologia;
import br.com.medlembrete.dominio.posologia.FabricaDePosologia;
import br.com.medlembrete.dominio.posologia.Posologia;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.Collections;
import org.springframework.data.domain.AbstractAggregateRoot;

@Entity
@Table(name = "tratamento")
public class Tratamento extends AbstractAggregateRoot<Tratamento> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Medicamento medicamento;

    @Embedded
    private ConfiguracaoPosologia configuracaoPosologia;

    @Embedded
    private Periodo periodo;

    @Enumerated(EnumType.STRING)
    private StatusTratamento status = StatusTratamento.RASCUNHO;

    protected Tratamento() {
    }

    Tratamento(ConstrutorDeTratamento construtor) {
        this.medicamento = construtor.medicamento();
        this.configuracaoPosologia = construtor.configuracaoPosologia();
        this.periodo = construtor.periodo();
    }

    public static ConstrutorDeTratamento doMedicamento(Medicamento medicamento) {
        return new ConstrutorDeTratamento(medicamento);
    }

    public void ativar() {
        this.status = status.ativar();
        registerEvent(new TratamentoAtivado(this));
    }

    public void pausar() {
        this.status = status.pausar();
        registerEvent(new TratamentoPausado(this));
    }

    public void encerrar() {
        this.status = status.encerrar();
        registerEvent(new TratamentoEncerrado(this));
    }

    public void alterarPosologia(ConfiguracaoPosologia novaConfiguracao) {
        exigirAlteravel();
        this.configuracaoPosologia = novaConfiguracao;
        registerEvent(new PosologiaAlterada(this));
    }

    public boolean conflitaCom(Tratamento outro) {
        return medicamento.compartilhaPrincipioAtivoCom(outro.medicamento)
                && periodo.sobrepoe(outro.periodo)
                && compartilhaHorarioCom(outro);
    }

    public Posologia posologia() {
        return FabricaDePosologia.criar(configuracaoPosologia);
    }

    public boolean estaAtivo() {
        return status.estaAtivo();
    }

    public Long id() {
        return id;
    }

    public Medicamento medicamento() {
        return medicamento;
    }

    public Periodo periodo() {
        return periodo;
    }

    public StatusTratamento status() {
        return status;
    }

    private boolean compartilhaHorarioCom(Tratamento outro) {
        return !Collections.disjoint(posologia().horariosDiarios(), outro.posologia().horariosDiarios());
    }

    private void exigirAlteravel() {
        if (!status.permiteAlteracao()) {
            throw new TransicaoInvalidaException("alterar a posologia de", status.name());
        }
    }
}
