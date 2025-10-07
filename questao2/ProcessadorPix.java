// Concrete Product - implementação específica para PIX
public class ProcessadorPix implements ProcessadorPagamento {
    
    @Override
    public void processar(double valor) {
        // Lógica específica: geração de QR Code, chave PIX
        System.out.println("Processando pagamento via PIX");
        System.out.println("Valor: R$ " + String.format("%.2f", valor));
        System.out.println("Chave PIX: pagamentos@empresa.com.br");
        System.out.println("QR Code gerado");
        System.out.println("Status: Confirmado instantaneamente\n");
    }
    
    @Override
    public String obterTipo() {
        return "PIX";
    }
}
