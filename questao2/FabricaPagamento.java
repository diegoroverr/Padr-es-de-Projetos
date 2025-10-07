// Creator - classe abstrata que declara o Factory Method
public abstract class FabricaPagamento {
    
    // Factory Method - subclasses decidem qual classe instanciar
    public abstract ProcessadorPagamento criarProcessador();
    
    // Método template que usa o Factory Method
    public void executarPagamento(double valor) {
        ProcessadorPagamento processador = criarProcessador();
        System.out.println("=== Iniciando pagamento via " + processador.obterTipo() + " ===");
        processador.processar(valor);
    }
}
