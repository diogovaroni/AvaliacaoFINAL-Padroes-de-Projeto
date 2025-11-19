// O Strategy é o padrão escolhido para esse exercício porque permite que cada modelo de cálculo
// seja isolado em sua própria classe, seguindo o princípio da Responsabilidade Única (SRP).

public class Cliente {

    public static void main(String[] args) {

        // Constrói o contexto com a estratégia inicial (risco agressivo)
        AnalisadorRisco analisador = new AnalisadorRisco(new RiscoAgressivo());

        // Executa a estratégia
        System.out.println("Risco agressivo: " + analisador.executarCalculo());

        // Troca de estratégia em tempo de execução
        analisador.setEstrategia(new RiscoModerado());

        System.out.println("Risco moderado: " + analisador.executarCalculo());

        // Nova troca de estratégia
        analisador.setEstrategia(new RiscoConservador());

        System.out.println("Risco conservador: " + analisador.executarCalculo());
    }
}

