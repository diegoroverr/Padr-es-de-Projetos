// Product - interface comum para todos os processadores
public interface ProcessadorPagamento {
    void processar(double valor);
    String obterTipo();
}
