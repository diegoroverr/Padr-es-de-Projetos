// Concrete Creator - implementa Factory Method para boleto
public class FabricaBoleto extends FabricaPagamento {
    
    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorBoleto();
    }
}
