package br.com.medlembrete.infraestrutura;

import br.com.medlembrete.dominio.lembrete.FabricaDeLembrete;
import br.com.medlembrete.dominio.tratamento.DetectorDeConflitos;
import br.com.medlembrete.dominio.tratamento.GeradorDeDoses;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfiguracaoDeDominio {

    @Bean
    public DetectorDeConflitos detectorDeConflitos() {
        return new DetectorDeConflitos();
    }

    @Bean
    public GeradorDeDoses geradorDeDoses() {
        return new GeradorDeDoses();
    }

    @Bean
    public FabricaDeLembrete fabricaDeLembrete() {
        return new FabricaDeLembrete();
    }
}
