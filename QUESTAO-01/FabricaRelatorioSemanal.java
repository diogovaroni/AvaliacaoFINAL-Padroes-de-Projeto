// Fábrica concreta para criação de relatórios semanais.
public class FabricaRelatorioSemanal implements iFabricaRelatorio {

    @Override
    public iRelatorio criarRelatorio() {
        return new RelatorioSemanal();
    }
}
