// Classe Contexto, responsável por receber e utilizar a estratégia desejada.
public class AnalisadorRisco {

    // Injeção de dependência da estratégia
    private iPerfilRisco estrategia;

    // Construtor com a estratégia inicial
    public AnalisadorRisco(iPerfilRisco estrategia) {
        this.estrategia = estrategia;
    }

    // Permite trocar a estratégia em tempo de execução
    public void setEstrategia(iPerfilRisco novaEstrategia) {
        this.estrategia = novaEstrategia;
    }

    // Método que executa o algoritmo da estratégia selecionada
    public double executarCalculo() {
        return this.estrategia.calcularRisco();
    }
}
