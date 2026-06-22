package br.com.medlembrete.dominio.tratamento;

public enum StatusTratamento {

    RASCUNHO {
        @Override
        public StatusTratamento ativar() {
            return ATIVO;
        }

        @Override
        public boolean permiteAlteracao() {
            return true;
        }
    },

    ATIVO {
        @Override
        public StatusTratamento pausar() {
            return PAUSADO;
        }

        @Override
        public StatusTratamento encerrar() {
            return ENCERRADO;
        }

        @Override
        public boolean permiteAlteracao() {
            return true;
        }

        @Override
        public boolean estaAtivo() {
            return true;
        }
    },

    PAUSADO {
        @Override
        public StatusTratamento ativar() {
            return ATIVO;
        }

        @Override
        public StatusTratamento encerrar() {
            return ENCERRADO;
        }
    },

    ENCERRADO;

    public StatusTratamento ativar() {
        throw recusar("ativar");
    }

    public StatusTratamento pausar() {
        throw recusar("pausar");
    }

    public StatusTratamento encerrar() {
        throw recusar("encerrar");
    }

    public boolean permiteAlteracao() {
        return false;
    }

    public boolean estaAtivo() {
        return false;
    }

    private TransicaoInvalidaException recusar(String operacao) {
        return new TransicaoInvalidaException(operacao, name());
    }
}
