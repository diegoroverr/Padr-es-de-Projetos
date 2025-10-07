// Concrete Creator - implementa Factory Method para cartão
public class FabricaCartaoCredito extends FabricaPagamento {
    
    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorCartaoCredito();
    }
}
