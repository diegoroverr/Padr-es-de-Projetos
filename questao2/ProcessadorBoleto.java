// Concrete Product - implementação específica para boleto
public class ProcessadorBoleto implements ProcessadorPagamento {
    
    @Override
    public void processar(double valor) {
        // Lógica específica: geração de código de barras, prazo de vencimento
        System.out.println("Processando pagamento via Boleto Bancário");
        System.out.println("Valor: R$ " + String.format("%.2f", valor));
        System.out.println("Código de barras: 34191.79001 01043.510047 91020.150008 1 84290000000500");
        System.out.println("Vencimento: 3 dias úteis");
        System.out.println("Status: Aguardando pagamento\n");
    }
    
    @Override
    public String obterTipo() {
        return "Boleto Bancário";
    }
}
