
// A escolha pelo FACTORY para este exercício é devido à facilidade
// de encapsular o processo de criação de objetos em fábricas

public class Principal {

    public static void main(String[] args) {

        SistemaGestor gestor = new SistemaGestor();

        System.out.println(gestor.gerarRelatorio(new FabricaRelatorioDiario()));
        System.out.println(gestor.gerarRelatorio(new FabricaRelatorioSemanal()));

        // Observação: o sistema está pronto para receber novos relatórios,
        // basta criar nova classe concreta e uma nova fábrica,
        // sem modificar código existente.
    }
}
