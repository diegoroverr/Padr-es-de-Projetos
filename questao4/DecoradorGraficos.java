// Concrete Decorator - adiciona representação gráfica
public class DecoradorGraficos extends RelatorioDecorator {
    
    public DecoradorGraficos(Relatorio relatorio) {
        super(relatorio);
    }
    
    @Override
    public String gerar() {
        String relatorioOriginal = super.gerar();
        return relatorioOriginal + adicionarGraficos();
    }
    
    private String adicionarGraficos() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- GRÁFICO DE VENDAS ---\n");
        sb.append("Pedido #001: ████████████████ (150.00)\n");
        sb.append("Pedido #002: ██████████████████████████████████ (320.50)\n");
        sb.append("Pedido #003: █████████ (89.90)\n");
        sb.append("Pedido #004: █████████████████████████████████████████████ (450.00)\n");
        return sb.toString();
    }
}
