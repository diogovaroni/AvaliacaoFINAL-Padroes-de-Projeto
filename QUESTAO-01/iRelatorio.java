// Interface Produto
// Todos os tipos de relatórios seguem o mesmo contrato: gerar um conteúdo.
// Permite trocar ou adicionar novos relatórios sem modificar clientes.
public interface iRelatorio {
    String gerarConteudo();
}

