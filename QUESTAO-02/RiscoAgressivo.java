// Estratégia Concreta - Modelo Agressivo
// Implementa uma lógica específica para perfis mais arrojados.
public class RiscoAgressivo implements iPerfilRisco {

    @Override
    public double calcularRisco() {
        // Demonstração de lógica agressiva
        return 0.85; // percentual de risco alto
    }
}

