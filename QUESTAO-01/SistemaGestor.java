// Classe Cliente que utiliza o Factory Method.
// O cliente desconhece quais classes concretas estão sendo instanciadas,
// dependendo apenas da abstração iFabricaRelatorio.
public class SistemaGestor {

    public String gerarRelatorio(iFabricaRelatorio fabrica) {
        iRelatorio relatorio = fabrica.criarRelatorio();
        return relatorio.gerarConteudo();
    }
}
