// Interface da Fábrica Abstrata
// Define o Factory Method que deve ser implementado por cada fábrica concreta.
// Cada fábrica cria um tipo específico de relatório, garantindo isolamento
// entre as classes concretas e o código principal (OCP).
public interface iFabricaRelatorio {
    iRelatorio criarRelatorio();
}