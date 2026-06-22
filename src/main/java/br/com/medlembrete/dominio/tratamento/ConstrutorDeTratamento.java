package br.com.medlembrete.dominio.tratamento;

import br.com.medlembrete.dominio.medicamento.Medicamento;
import br.com.medlembrete.dominio.posologia.ConfiguracaoPosologia;
import java.util.Objects;

public final class ConstrutorDeTratamento {

    private final Medicamento medicamento;
    private ConfiguracaoPosologia configuracaoPosologia;
    private Periodo periodo;

    ConstrutorDeTratamento(Medicamento medicamento) {
        this.medicamento = Objects.requireNonNull(medicamento, "Medicamento é obrigatório");
    }

    public ConstrutorDeTratamento comPosologia(ConfiguracaoPosologia configuracaoPosologia) {
        this.configuracaoPosologia = configuracaoPosologia;
        return this;
    }

    public ConstrutorDeTratamento durante(Periodo periodo) {
        this.periodo = periodo;
        return this;
    }

    public Tratamento construir() {
        exigirPosologiaValida();
        exigirPeriodoDefinido();
        return new Tratamento(this);
    }

    Medicamento medicamento() {
        return medicamento;
    }

    ConfiguracaoPosologia configuracaoPosologia() {
        return configuracaoPosologia;
    }

    Periodo periodo() {
        return periodo;
    }

    private void exigirPosologiaValida() {
        if (configuracaoPosologia == null) {
            throw new TratamentoInvalidoException("Tratamento exige uma posologia válida (RN01)");
        }
    }

    private void exigirPeriodoDefinido() {
        if (periodo == null) {
            throw new TratamentoInvalidoException("Tratamento exige um período definido");
        }
    }
}
