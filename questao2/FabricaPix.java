// Concrete Creator - implementa Factory Method para PIX
public class FabricaPix extends FabricaPagamento {
    
    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorPix();
    }
}
