// Concrete Product - implementação específica para cartão de crédito
public class ProcessadorCartaoCredito implements ProcessadorPagamento {
    
    @Override
    public void processar(double valor) {
        // Lógica específica: validação de cartão, comunicação com operadora
        System.out.println("Processando pagamento via Cartão de Crédito");
        System.out.println("Valor: R$ " + String.format("%.2f", valor));
        System.out.println("Parcelamento disponível");
        System.out.println("Status: Aprovado\n");
    }
    
    @Override
    public String obterTipo() {
        return "Cartão de Crédito";
    }
}
