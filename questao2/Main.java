/*
 * QUESTÃO 2 - Plataforma de Pagamentos
 * 
 * PADRÃO UTILIZADO: Factory Method
 * 
 * JUSTIFICATIVA:
 * O Factory Method foi escolhido porque permite que o código cliente trabalhe
 * com uma interface abstrata (FabricaPagamento) sem conhecer as classes concretas
 * dos processadores. A criação dos objetos é delegada para subclasses específicas,
 * permitindo configuração dinâmica do meio de pagamento. Isso desacopla o código
 * principal dos detalhes de instanciação e facilita adição de novos meios de pagamento.
 */

public class Main {
    public static void main(String[] args) {
        // Configuração pode vir de arquivo, banco de dados, etc.
        String meioPagamento = "PIX"; // Configurável
        double valor = 150.00;
        
        FabricaPagamento fabrica = obterFabrica(meioPagamento);
        fabrica.executarPagamento(valor);
        
        // Demonstração com outros meios
        fabrica = obterFabrica("CARTAO");
        fabrica.executarPagamento(250.00);
        
        fabrica = obterFabrica("BOLETO");
        fabrica.executarPagamento(500.00);
    }
    
    // Método auxiliar para selecionar a fábrica baseado em configuração
    private static FabricaPagamento obterFabrica(String tipo) {
        switch (tipo.toUpperCase()) {
            case "CARTAO":
                return new FabricaCartaoCredito();
            case "BOLETO":
                return new FabricaBoleto();
            case "PIX":
                return new FabricaPix();
            default:
                throw new IllegalArgumentException("Meio de pagamento não suportado: " + tipo);
        }
    }
}
