// Interface da Estratégia
// Define o contrato que todas as estratégias de cálculo devem seguir.
// O método calcularRisco poderá ser implementado de várias formas,
// garantindo flexibilidade e substituição dinâmica das estratégias.
public interface iPerfilRisco {
    double calcularRisco();
}

