// Produto Concreto - Relatório Diário
public class RelatorioDiario implements iRelatorio {

    @Override
    public String gerarConteudo() {
        return "Relatório Diário: dados operacionais das últimas 24 horas.";
    }
}