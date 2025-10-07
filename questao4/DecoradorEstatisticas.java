// Concrete Decorator - adiciona estatísticas de faturamento
public class DecoradorEstatisticas extends RelatorioDecorator {
    
    public DecoradorEstatisticas(Relatorio relatorio) {
        super(relatorio);
    }
    
    @Override
    public String gerar() {
        // Mantém conteúdo original e adiciona estatísticas
        String relatorioOriginal = super.gerar();
        return relatorioOriginal + adicionarEstatisticas();
    }
    
    private String adicionarEstatisticas() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- ESTATÍSTICAS DE FATURAMENTO ---\n");
        sb.append("Total de pedidos: 4\n");
        sb.append("Faturamento total: R$ 1.010,40\n");
        sb.append("Ticket médio: R$ 252,60\n");
        sb.append("Maior venda: R$ 450,00\n");
        sb.append("Menor venda: R$ 89,90\n");
        return sb.toString();
    }
}
