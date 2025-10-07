import java.util.ArrayList;
import java.util.List;

// Concrete Component - relatório básico com informações essenciais
public class RelatorioBasico implements Relatorio {
    private List<String> pedidos;
    
    public RelatorioBasico() {
        this.pedidos = new ArrayList<>();
        // Simula alguns pedidos
        pedidos.add("Pedido #001 - R$ 150.00");
        pedidos.add("Pedido #002 - R$ 320.50");
        pedidos.add("Pedido #003 - R$ 89.90");
        pedidos.add("Pedido #004 - R$ 450.00");
    }
    
    @Override
    public String gerar() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== RELATÓRIO DE VENDAS ===\n\n");
        sb.append("Lista de Pedidos:\n");
        for (String pedido : pedidos) {
            sb.append("  - ").append(pedido).append("\n");
        }
        return sb.toString();
    }
}
