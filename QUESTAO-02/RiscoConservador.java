// Estratégia Concreta - Modelo Conservador
public class RiscoConservador implements iPerfilRisco {

    @Override
    public double calcularRisco() {
        // Demonstração lógica conservadora
        return 0.25;
    }
}

