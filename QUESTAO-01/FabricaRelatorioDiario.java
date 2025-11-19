// Fábrica concreta para criação de relatórios diários.
public class FabricaRelatorioDiario implements iFabricaRelatorio {

    @Override
    public iRelatorio criarRelatorio() {
        return new RelatorioDiario();
    }
}

